// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_InputSingleMedia extends TLObject {
    public static final int constructor = 0x1cc6e91f;

    public int flags;
    public TLRPC.InputMedia media;
    public long random_id;
    public String message;
    public ArrayList<TLRPC.MessageEntity> entities = new ArrayList<>();

    public static TLGen_InputSingleMedia TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_InputSingleMedia result = TLGen_InputSingleMedia.constructor != constructor ? null : new TLGen_InputSingleMedia();
        return TLdeserialize("inputSingleMedia", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "inputSingleMedia";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        media = TLRPC.InputMedia.TLdeserialize(stream, stream.readInt32(exception), exception);
        random_id = stream.readInt64(exception);
        message = stream.readString(exception);
        if (hasFlag(flags, FLAG_0)) {
            entities = Vector.deserialize(stream, TLRPC.MessageEntity::TLdeserialize, exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        media.serializeToStream(stream);
        stream.writeInt64(random_id);
        stream.writeString(message);
        if (hasFlag(flags, FLAG_0)) {
            Vector.serialize(stream, entities);
        }
    }
}
