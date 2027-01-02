// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;

public class TLGen_GroupCallMessage_groupCallMessage extends TLGen_GroupCallMessage {
    public static final int constructor = 0x1a8afc7e;

    private int flags;

    @Override
    public String getName() {
        return "groupCallMessage";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        from_admin = hasFlag(flags, FLAG_1);
        id = stream.readInt32(exception);
        from_id = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
        date = stream.readInt32(exception);
        message = TLRPC.TL_textWithEntities.TLdeserialize(stream, stream.readInt32(exception), exception);
        if (hasFlag(flags, FLAG_0)) {
            paid_message_stars = stream.readInt64(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_1, from_admin);
        stream.writeInt32(flags);
        stream.writeInt32(id);
        from_id.serializeToStream(stream);
        stream.writeInt32(date);
        message.serializeToStream(stream);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt64(paid_message_stars);
        }
    }
}
