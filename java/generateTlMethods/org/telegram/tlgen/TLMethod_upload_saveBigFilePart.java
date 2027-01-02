// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_upload_saveBigFilePart extends TLMethod<TLEnumObject<TLGen_Bool>> {
    public static final int constructor = 0xde7b673d;

    public long file_id;
    public int file_part;
    public int file_total_parts;
    public NativeByteBuffer bytes;

    @Override
    public String getName() {
        return "upload.saveBigFilePart";
    }

    @Override
    public TLEnumObject<TLGen_Bool> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLEnumObject.TLdeserialize(stream, constructor, exception, TLGen_Bool::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(file_id);
        stream.writeInt32(file_part);
        stream.writeInt32(file_total_parts);
        stream.writeByteBuffer(bytes);
    }

    @Override
    public void freeResources() {
        if (disableFree) {
            return;
        }
        if (bytes != null) {
            bytes.reuse();
            bytes = null;
        }
    }
}
