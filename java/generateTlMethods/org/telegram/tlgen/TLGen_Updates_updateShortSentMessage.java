// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

public final class TLGen_Updates_updateShortSentMessage extends TLGen_Updates {
    public static final int constructor = 0x9015e101;

    public TLRPC.MessageMedia media;

    @Override
    public String getName() {
        return "updateShortSentMessage";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        out = hasFlag(flags, FLAG_1);
        id = stream.readInt32(exception);
        pts = stream.readInt32(exception);
        pts_count = stream.readInt32(exception);
        date = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_9)) {
            media = TLRPC.MessageMedia.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_7)) {
            entities = Vector.deserialize(stream, TLRPC.MessageEntity::TLdeserialize, exception);
        }
        if (hasFlag(flags, FLAG_25)) {
            ttl_period = stream.readInt32(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        stream.writeInt32(id);
        stream.writeInt32(pts);
        stream.writeInt32(pts_count);
        stream.writeInt32(date);
        if (hasFlag(flags, FLAG_9)) {
            media.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_7)) {
            Vector.serialize(stream, entities);
        }
        if (hasFlag(flags, FLAG_25)) {
            stream.writeInt32(ttl_period);
        }
    }
}
