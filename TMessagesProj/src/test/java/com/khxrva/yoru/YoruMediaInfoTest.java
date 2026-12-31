package com.khxrva.yoru;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import org.junit.Test;

import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.Random;

public class YoruMediaInfoTest {

    private static byte[] join(byte[]... parts) {
        ByteArrayOutputStream result = new ByteArrayOutputStream();
        for (byte[] part : parts) {
            result.write(part, 0, part.length);
        }
        return result.toByteArray();
    }

    private static byte[] text(String value) {
        return value.getBytes(StandardCharsets.ISO_8859_1);
    }

    private static byte[] number(int value) {
        return ByteBuffer.allocate(4).putInt(value).array();
    }

    private static byte[] segment(int marker, byte[] content) {
        return join(new byte[]{(byte) 0xFF, (byte) marker}, ByteBuffer.allocate(2).putShort((short) (content.length + 2)).array(), content);
    }

    private static byte[] photo(byte[]... segments) {
        return join(new byte[]{(byte) 0xFF, (byte) 0xD8}, join(segments), new byte[]{(byte) 0xFF, (byte) 0xD9});
    }

    private static byte[] jfif(int units, int density) {
        return segment(0xE0, new byte[]{'J', 'F', 'I', 'F', 0, 1, 1, (byte) units, 0, (byte) density, 0, (byte) density, 0, 0});
    }

    private static byte[] exif(ByteOrder order, int latitude) {
        ByteBuffer data = ByteBuffer.allocate(128).order(order);
        data.put(text(order == ByteOrder.BIG_ENDIAN ? "MM" : "II")).putShort((short) 42).putInt(8);
        data.putShort((short) 1).putShort((short) 0x8825).putShort((short) 4).putInt(1).putInt(26).putInt(0);
        data.putShort((short) 4);
        data.putShort((short) 1).putShort((short) 2).putInt(2).put(text("S\0\0\0"));
        data.putShort((short) 2).putShort((short) 5).putInt(3).putInt(80);
        data.putShort((short) 3).putShort((short) 2).putInt(2).put(text("E\0\0\0"));
        data.putShort((short) 4).putShort((short) 5).putInt(3).putInt(104);
        data.position(80);
        data.putInt(latitude).putInt(1).putInt(30).putInt(1).putInt(36).putInt(1);
        data.putInt(20).putInt(1).putInt(0).putInt(1).putInt(0).putInt(1);
        return segment(0xE1, join(text("Exif\0\0"), data.array()));
    }

    @Test
    public void readsPhotos() {
        for (ByteOrder order : new ByteOrder[]{ByteOrder.BIG_ENDIAN, ByteOrder.LITTLE_ENDIAN}) {
            assertArrayEquals(new double[]{-10.51, 20}, YoruMediaInfo.parsePhoto(photo(exif(order, 10))).location, 1e-9);
            assertNull(YoruMediaInfo.parsePhoto(photo(exif(order, 95))).location);
        }
        byte[] icc = new byte[64];
        System.arraycopy(text("ICC_PROFILE"), 0, icc, 0, 11);
        icc[17] = 60;
        icc[22] = 4;
        icc[23] = 0x30;
        icc[38] = 7;
        icc[39] = (byte) 0xE0;
        assertEquals("Android", YoruMediaInfo.parsePhoto(photo(jfif(0, 1), segment(0xE2, icc))).platform);
        assertEquals("Desktop", YoruMediaInfo.parsePhoto(photo(jfif(1, 96))).platform);
        assertEquals("", YoruMediaInfo.parsePhoto(photo(jfif(0, 1))).platform);
        assertEquals("", YoruMediaInfo.parsePhoto(photo()).platform);
    }

    private static byte[] page(String... packets) {
        byte[] laces = new byte[packets.length];
        for (int i = 0; i < packets.length; i++) {
            laces[i] = (byte) packets[i].length();
        }
        return join(text("OggS"), new byte[22], new byte[]{(byte) packets.length}, laces, text(String.join("", packets)));
    }

    private static byte[] voice(String vendor) {
        return join(page("OpusHead"), page("OpusTags" + (char) vendor.length() + "\0\0\0" + vendor));
    }

    @Test
    public void readsVoices() {
        assertEquals("Android", YoruMediaInfo.parseVoice(voice("libopus unknown-fixed")).platform);
        assertEquals("iOS", YoruMediaInfo.parseVoice(voice("libopus 1.5.1")).platform);
        assertEquals("Desktop", YoruMediaInfo.parseVoice(voice("Lavf61.7.100")).platform);
        assertEquals("", YoruMediaInfo.parseVoice(voice("other")).platform);
        assertEquals("", YoruMediaInfo.parseVoice(page("text")).platform);
    }

    private static byte[] box(String type, byte[]... content) {
        byte[] data = join(content);
        return join(number(data.length + 8), text(type), data);
    }

    private static byte[] track(String type, String name, int language) {
        byte[] header = new byte[24];
        header[20] = (byte) (language >> 8);
        header[21] = (byte) language;
        return box("trak", box("mdia", box("mdhd", header), box("hdlr", new byte[8], text(type), new byte[12], text(name + "\0"))));
    }

    @Test
    public void readsRoundVideos() {
        int english = 5 << 10 | 14 << 5 | 7;
        int undefined = 21 << 10 | 14 << 5 | 4;
        byte[] android = box("ftyp", text("isom"), number(512), text("isomiso2avc1mp41"));
        byte[] apple = box("ftyp", text("mp42"), number(1), text("isommp41mp42"));
        byte[] encoder = box("udta", box("meta", new byte[4], box("ilst", box("\u00A9too", box("data", number(1), number(0), text("Lavf61.7.100"))))));
        assertEquals("Android", YoruMediaInfo.parseRoundVideo(join(android, box("moov", track("vide", "VideoHandle", english), track("soun", "SoundHandle", english)))).platform);
        assertEquals("iOS", YoruMediaInfo.parseRoundVideo(join(apple, box("moov", track("vide", "Core Media Video", undefined), track("soun", "Core Media Audio", undefined)))).platform);
        assertEquals("Desktop", YoruMediaInfo.parseRoundVideo(join(android, box("moov", track("vide", "VideoHandler", undefined), track("soun", "SoundHandler", undefined), encoder))).platform);
        assertEquals("", YoruMediaInfo.parseRoundVideo(join(android, box("moov", track("vide", "VideoHandle", english)))).platform);
    }

    @Test
    public void survivesGarbage() {
        Random random = new Random(1);
        byte[][] samples = {photo(jfif(0, 1), exif(ByteOrder.LITTLE_ENDIAN, 10)), voice("tweb"), join(box("ftyp", text("isom"), number(512)), box("moov", track("vide", "a", 1)))};
        for (int i = 0; i < 30000; i++) {
            byte[] data = samples[i % 3].clone();
            for (int j = random.nextInt(6); j >= 0; j--) {
                data[random.nextInt(data.length)] = (byte) random.nextInt();
            }
            YoruMediaInfo.parsePhoto(data);
            YoruMediaInfo.parseVoice(data);
            YoruMediaInfo.parseRoundVideo(data);
        }
    }
}
