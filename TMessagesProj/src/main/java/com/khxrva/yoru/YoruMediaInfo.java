package com.khxrva.yoru;

import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

public final class YoruMediaInfo {

    private static final int MAX_SCAN = 256 * 1024;
    private static final int MAX_VIDEO = 32 * 1024 * 1024;
    private static final int MAX_BOXES = 4096;
    private static final int MAX_DEPTH = 16;
    private static final String ENCODER = "\u00A9too";

    private static final int[] LUMA = {
            16, 11, 12, 14, 12, 10, 16, 14, 13, 14, 18, 17, 16, 19, 24, 40,
            26, 24, 22, 22, 24, 49, 35, 37, 29, 40, 58, 51, 61, 60, 57, 51,
            56, 55, 64, 72, 92, 78, 64, 68, 87, 69, 55, 56, 80, 109, 81, 87,
            95, 98, 103, 104, 103, 62, 77, 113, 121, 112, 100, 120, 92, 101, 103, 99,
    };

    public String platform = "";
    public double[] location;

    private YoruMediaInfo() {
    }

    public static YoruMediaInfo photo(File file) throws IOException {
        return parsePhoto(read(file, MAX_SCAN));
    }

    public static YoruMediaInfo voice(File file) throws IOException {
        return parseVoice(read(file, MAX_SCAN));
    }

    public static YoruMediaInfo roundVideo(File file) throws IOException {
        return file.length() > MAX_VIDEO ? new YoruMediaInfo() : parseRoundVideo(read(file, MAX_VIDEO));
    }

    private static byte[] read(File file, int limit) throws IOException {
        byte[] result = new byte[(int) Math.min(file.length(), limit)];
        try (DataInputStream input = new DataInputStream(new FileInputStream(file))) {
            input.readFully(result);
        }
        return result;
    }

    private static final class Bytes {
        final byte[] data;
        final int start;
        final int size;

        Bytes(byte[] data, int start, int size) {
            this.data = data;
            this.start = start;
            this.size = size;
        }

        boolean has(long at, long length) {
            return at >= 0 && length >= 0 && at + length <= size;
        }

        int u8(long at) {
            return has(at, 1) ? data[start + (int) at] & 255 : 0;
        }

        int u16(long at, boolean little) {
            return little ? u8(at) | u8(at + 1) << 8 : u8(at) << 8 | u8(at + 1);
        }

        long u32(long at, boolean little) {
            return little ? u16(at, true) | (long) u16(at + 2, true) << 16 : (long) u16(at, false) << 16 | u16(at + 2, false);
        }

        int u16(long at) {
            return u16(at, false);
        }

        long u32(long at) {
            return u32(at, false);
        }

        String text(long at, long length) {
            return has(at, length) ? new String(data, start + (int) at, (int) length, StandardCharsets.ISO_8859_1) : "";
        }

        boolean is(long at, String prefix) {
            return has(at, prefix.length()) && text(at, prefix.length()).equals(prefix);
        }
    }

    private static final class Icc {
        long length;
        int version;
        int year;
        String description = "";
    }

    static YoruMediaInfo parsePhoto(byte[] data) {
        YoruMediaInfo result = new YoruMediaInfo();
        Bytes bytes = new Bytes(data, 0, data.length);
        if (bytes.u16(0) != 0xFFD8) {
            return result;
        }
        int units = -1;
        int density = 0;
        int quality = -1;
        boolean table = false;
        Icc icc = new Icc();
        int at = 2;
        while (at + 4 <= data.length) {
            int marker = bytes.u8(at + 1);
            if (bytes.u8(at) != 0xFF || marker == 0xD9 || marker == 0xDA) {
                break;
            } else if (marker == 0xFF) {
                at++;
                continue;
            } else if (marker == 0x01 || marker >= 0xD0 && marker <= 0xD7) {
                at += 2;
                continue;
            }
            int size = bytes.u16(at + 2) - 2;
            if (size < 0 || !bytes.has(at + 4, size)) {
                break;
            }
            Bytes segment = new Bytes(data, at + 4, size);
            if (marker == 0xE0 && size >= 14 && segment.is(0, "JFIF")) {
                units = segment.u8(7);
                density = segment.u16(8);
            } else if (marker == 0xE1 && result.location == null && segment.is(0, "Exif")) {
                result.location = location(new Bytes(data, at + 10, Math.max(0, size - 6)));
            } else if (marker == 0xE2 && icc.length == 0 && size >= 50 && segment.is(0, "ICC_PROFILE")) {
                icc.length = segment.u32(14);
                icc.version = segment.u16(22);
                icc.year = segment.u16(38);
                icc.description = description(segment, 14);
            } else if (marker == 0xDB) {
                for (int offset = 0; offset < size; ) {
                    boolean wide = segment.u8(offset) >> 4 != 0;
                    int length = wide ? 128 : 64;
                    if (!segment.has(offset + 1, length)) {
                        break;
                    } else if (!table && !wide && (segment.u8(offset) & 15) == 0) {
                        table = true;
                        quality = quality(segment, offset + 1);
                    }
                    offset += 1 + length;
                }
            }
            at += 4 + size;
        }
        result.platform = photoPlatform(units, density, quality, icc);
        return result;
    }

    private static String description(Bytes bytes, int profile) {
        long tags = Math.min(bytes.u32(profile + 128), 64);
        for (int i = 0; i < tags; i++) {
            int entry = profile + 132 + i * 12;
            if (!bytes.has(entry, 12)) {
                break;
            } else if (!bytes.is(entry, "desc")) {
                continue;
            }
            long offset = profile + bytes.u32(entry + 4);
            long size = bytes.u32(entry + 8);
            if (size < 12 || !bytes.has(offset, size)) {
                break;
            } else if (bytes.is(offset, "desc")) {
                return bytes.text(offset + 12, Math.max(0, Math.min(bytes.u32(offset + 8) - 1, size - 12)));
            } else if (bytes.is(offset, "mluc")) {
                long length = Math.min(bytes.u32(offset + 20), 512);
                long text = offset + bytes.u32(offset + 24);
                if (text + length > offset + size) {
                    break;
                }
                StringBuilder result = new StringBuilder();
                for (int j = 0; j + 2 <= length; j += 2) {
                    result.append((char) bytes.u16(text + j));
                }
                return result.toString();
            }
            break;
        }
        return "";
    }

    private static int quality(Bytes bytes, int at) {
        for (int quality = 100; quality > 0; quality--) {
            int scale = quality < 50 ? 5000 / quality : 200 - quality * 2;
            int i = 0;
            while (i < 64 && bytes.u8(at + i) == Math.max(1, Math.min(255, (LUMA[i] * scale + 50) / 100))) {
                i++;
            }
            if (i == 64) {
                return quality;
            }
        }
        return -1;
    }

    private static long find(Bytes bytes, boolean little, long directory, int tag) {
        int count = bytes.u16(directory, little);
        for (int i = 0; i < count; i++) {
            long entry = directory + 2 + i * 12L;
            if (!bytes.has(entry, 12)) {
                break;
            } else if (bytes.u16(entry, little) == tag) {
                return entry;
            }
        }
        return -1;
    }

    private static double coordinate(Bytes bytes, boolean little, long directory, int tag, char negative) {
        long reference = find(bytes, little, directory, tag);
        long value = find(bytes, little, directory, tag + 1);
        if (reference < 0 || value < 0 || bytes.u16(value + 2, little) != 5 || bytes.u32(value + 4, little) != 3) {
            return Double.NaN;
        }
        long at = bytes.u32(value + 8, little);
        double result = 0;
        int divider = 1;
        for (int i = 0; i < 3; i++) {
            long denominator = bytes.u32(at + i * 8 + 4, little);
            if (!bytes.has(at + i * 8, 8) || denominator == 0) {
                return Double.NaN;
            }
            result += (double) bytes.u32(at + i * 8, little) / denominator / divider;
            divider *= 60;
        }
        return bytes.u8(reference + 8) == negative ? -result : result;
    }

    private static double[] location(Bytes bytes) {
        boolean little = bytes.is(0, "II");
        if (!little && !bytes.is(0, "MM")) {
            return null;
        }
        long gps = find(bytes, little, bytes.u32(4, little), 0x8825);
        if (gps < 0) {
            return null;
        }
        long directory = bytes.u32(gps + 8, little);
        double latitude = coordinate(bytes, little, directory, 1, 'S');
        double longitude = coordinate(bytes, little, directory, 3, 'W');
        if (!(Math.abs(latitude) <= 90) || !(Math.abs(longitude) <= 180) || latitude == 0 && longitude == 0) {
            return null;
        }
        return new double[]{latitude, longitude};
    }

    private static String photoPlatform(int units, int density, int quality, Icc icc) {
        boolean skia = icc.version == 0x0430 && icc.year == 2016 || icc.description.startsWith("Google/Skia/");
        if (units < 0) {
            return "";
        } else if (units == 0) {
            if (density != 1) {
                return "";
            } else if (skia) {
                return "Android";
            } else if (icc.length != 0) {
                return "";
            }
            return quality == 72 ? "iOS" : quality == 75 ? "macOS" : "";
        } else if (units == 1 && density == 72) {
            if (skia) {
                return "Android";
            } else if (icc.version == 0x0240) {
                return "macOS";
            }
            return icc.version == 0x0440 && icc.length == 480 ? "Desktop" : "";
        }
        return icc.version == 0x0240 ? "macOS" : "Desktop";
    }

    private static boolean isFFmpeg(String encoder) {
        return encoder.matches("Lavf[0-9]+\\.[0-9]+\\.[0-9]+");
    }

    static YoruMediaInfo parseVoice(byte[] data) {
        YoruMediaInfo result = new YoruMediaInfo();
        Bytes bytes = new Bytes(data, 0, data.length);
        StringBuilder packet = new StringBuilder();
        boolean first = true;
        for (int at = 0; bytes.is(at, "OggS"); ) {
            int segments = bytes.u8(at + 26);
            int body = at + 27 + segments;
            for (int i = 0; i < segments; i++) {
                int lace = bytes.u8(at + 27 + i);
                if (!bytes.has(body, lace)) {
                    return result;
                }
                packet.append(bytes.text(body, lace));
                body += lace;
                if (lace == 255) {
                    continue;
                }
                byte[] content = packet.toString().getBytes(StandardCharsets.ISO_8859_1);
                Bytes current = new Bytes(content, 0, content.length);
                if (first && !current.is(0, "OpusHead")) {
                    return result;
                } else if (!first) {
                    long length = current.u32(8, true);
                    if (current.is(0, "OpusTags") && current.has(12, length)) {
                        result.platform = voicePlatform(current.text(12, length));
                    }
                    return result;
                }
                first = false;
                packet.setLength(0);
            }
            at = body;
        }
        return result;
    }

    private static String voicePlatform(String vendor) {
        switch (vendor) {
            case "libopus unknown-fixed":
                return "Android";
            case "libopus 1.5.1":
                return "iOS";
            case "libopus 1.3.1-fixed":
                return "macOS";
            case "libopus unknown":
                return "Telegram X";
            case "tweb":
                return "Web K";
            case "telegram-web-a":
                return "Web A";
            default:
                return isFFmpeg(vendor) ? "Desktop" : "";
        }
    }

    private static final class Track {
        String type = "";
        String name = "";
        String language;
        boolean media;
    }

    private static final class Movie {
        String major = "";
        long minor;
        final List<String> brands = new ArrayList<>();
        Track video;
        Track audio;
        String encoder;
        boolean found;
        boolean fragmented;
        int boxes;
    }

    private static boolean readBoxes(Bytes bytes, long at, long end, String parent, Movie movie, Track track, int depth) {
        if (depth > MAX_DEPTH) {
            return false;
        }
        while (at < end) {
            if (++movie.boxes > MAX_BOXES || end - at < 8) {
                return false;
            }
            String type = bytes.text(at + 4, 4);
            long size = bytes.u32(at);
            int header = 8;
            if (size == 1) {
                if (end - at < 16 || bytes.u32(at + 8) != 0) {
                    return false;
                }
                size = bytes.u32(at + 12);
                header = 16;
            } else if (size == 0) {
                size = end - at;
            }
            if (size < header || size > end - at) {
                return false;
            }
            long from = at + header;
            long payload = size - header;
            at += size;
            if (type.equals("ftyp") && parent.isEmpty()) {
                if (!movie.major.isEmpty() || payload < 8 || payload > 256 || payload % 4 != 0) {
                    return false;
                }
                movie.major = bytes.text(from, 4);
                movie.minor = bytes.u32(from + 4);
                for (long i = from + 8; i < at; i += 4) {
                    movie.brands.add(bytes.text(i, 4));
                }
            } else if (type.equals("moov") && parent.isEmpty()) {
                if (movie.found) {
                    return false;
                }
                movie.found = true;
                if (!readBoxes(bytes, from, at, type, movie, null, depth + 1)) {
                    return false;
                }
            } else if (type.equals("trak") && parent.equals("moov")) {
                Track next = new Track();
                if (!readBoxes(bytes, from, at, type, movie, next, depth + 1)) {
                    return false;
                }
                if (next.type.equals("vide")) {
                    if (movie.video != null) {
                        return false;
                    }
                    movie.video = next;
                } else if (next.type.equals("soun")) {
                    if (movie.audio != null) {
                        return false;
                    }
                    movie.audio = next;
                }
            } else if (type.equals("mdia") && parent.equals("trak") && track != null) {
                if (track.media) {
                    return false;
                }
                track.media = true;
                if (!readBoxes(bytes, from, at, type, movie, track, depth + 1)) {
                    return false;
                }
            } else if (type.equals("hdlr") && parent.equals("mdia") && track != null) {
                if (!track.type.isEmpty() || payload < 24 || payload > 256 || bytes.u32(from) != 0) {
                    return false;
                }
                track.type = bytes.text(from + 8, 4);
                track.name = bytes.text(from + 24, payload - 24);
                int zero = track.name.indexOf(0);
                if (zero >= 0) {
                    track.name = track.name.substring(0, zero);
                }
            } else if (type.equals("mdhd") && parent.equals("mdia") && track != null) {
                long version = bytes.u32(from);
                int offset = version != 0 ? 32 : 20;
                if (track.language != null || version != 0 && version != 0x01000000 || payload < offset + 4) {
                    return false;
                }
                int code = bytes.u16(from + offset);
                track.language = "" + (char) ((code >> 10 & 31) + 96) + (char) ((code >> 5 & 31) + 96) + (char) ((code & 31) + 96);
            } else if (type.equals("udta") && parent.equals("moov") || type.equals("ilst") && parent.equals("meta") || type.equals(ENCODER) && parent.equals("ilst")) {
                if (!readBoxes(bytes, from, at, type, movie, null, depth + 1)) {
                    return false;
                }
            } else if (type.equals("meta") && (parent.equals("udta") || parent.equals("moov"))) {
                if (payload < 4 || bytes.u32(from) != 0 || !readBoxes(bytes, from + 4, at, type, movie, null, depth + 1)) {
                    return false;
                }
            } else if (type.equals("data") && parent.equals(ENCODER)) {
                if (movie.encoder != null || payload < 8 || payload > 1024 || bytes.u32(from) != 1) {
                    return false;
                }
                movie.encoder = bytes.text(from + 8, payload - 8);
            } else if (type.equals("mvex") || type.equals("moof")) {
                movie.fragmented = true;
            }
        }
        return true;
    }

    private static boolean hasBrands(Movie movie, String... brands) {
        return movie.brands.size() == brands.length && new HashSet<>(movie.brands).containsAll(Arrays.asList(brands));
    }

    private static boolean hasTracks(Movie movie, String video, String audio, String language) {
        return movie.video.name.equals(video) && movie.audio.name.equals(audio) && language.equals(movie.video.language) && language.equals(movie.audio.language);
    }

    static YoruMediaInfo parseRoundVideo(byte[] data) {
        YoruMediaInfo result = new YoruMediaInfo();
        Movie movie = new Movie();
        if (!readBoxes(new Bytes(data, 0, data.length), 0, data.length, "", movie, null, 0) || movie.fragmented || movie.video == null || movie.audio == null) {
            return result;
        }
        if (movie.major.equals("isom") && movie.minor == 512 && hasBrands(movie, "isom", "iso2", "avc1", "mp41")) {
            if (movie.encoder == null && hasTracks(movie, "VideoHandle", "SoundHandle", "eng")) {
                result.platform = "Android";
            } else if (movie.encoder != null && isFFmpeg(movie.encoder) && hasTracks(movie, "VideoHandler", "SoundHandler", "und")) {
                result.platform = "Desktop";
            }
        } else if (movie.encoder == null && movie.major.equals("mp42") && movie.minor == 1 && hasBrands(movie, "isom", "mp41", "mp42") && hasTracks(movie, "Core Media Video", "Core Media Audio", "und")) {
            result.platform = "iOS";
        }
        return result;
    }
}
