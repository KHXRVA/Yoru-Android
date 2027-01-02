// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;
import org.telegram.tgnet.TLParseException;

public enum TLGen_storage_FileType implements TLEnum {
    fileGif(0xcae1aadf),
    fileJpeg(0x7efe0e),
    fileMov(0x4b09ebbc),
    fileMp3(0x528a0677),
    fileMp4(0xb3cea0e4),
    filePartial(0x40bc6f52),
    filePdf(0xae1e508d),
    filePng(0xa4f63c0),
    fileUnknown(0xaa963b05),
    fileWebp(0x1081464c);

    private final int constructor;

    TLGen_storage_FileType(int constructor) {
        this.constructor = constructor;
    }

    public static TLGen_storage_FileType TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_storage_FileType result = fromConstructor(constructor);
        if (result == null) {
            TLParseException.doThrowOrLog(stream, "storage.FileType", constructor, exception);
        }
        return result;
    }

    private static TLGen_storage_FileType fromConstructor(int constructor) {
        switch (constructor) {
            case 0xcae1aadf:
                return fileGif;
            case 0x7efe0e:
                return fileJpeg;
            case 0x4b09ebbc:
                return fileMov;
            case 0x528a0677:
                return fileMp3;
            case 0xb3cea0e4:
                return fileMp4;
            case 0x40bc6f52:
                return filePartial;
            case 0xae1e508d:
                return filePdf;
            case 0xa4f63c0:
                return filePng;
            case 0xaa963b05:
                return fileUnknown;
            case 0x1081464c:
                return fileWebp;
        }
        return null;
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
