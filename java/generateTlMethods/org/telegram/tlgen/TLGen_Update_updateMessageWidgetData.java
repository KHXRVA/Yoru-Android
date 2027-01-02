// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updateMessageWidgetData extends TLGen_Update {
    public static final int constructor = 0xbbb078dd;

    private int flags;
    public TLGen_Peer peer;
    public int msg_id;
    public String public_data;
    public long public_data_hash;
    public String chat_data;
    public int pts;
    public int pts_count;

    @Override
    public String getName() {
        return "updateMessageWidgetData";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        peer = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
        msg_id = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_0)) {
            public_data = stream.readString(exception);
            public_data_hash = stream.readInt64(exception);
        }
        if (hasFlag(flags, FLAG_1)) {
            chat_data = stream.readString(exception);
        }
        pts = stream.readInt32(exception);
        pts_count = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_1, chat_data != null);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
        stream.writeInt32(msg_id);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(public_data);
            stream.writeInt64(public_data_hash);
        }
        if (hasFlag(flags, FLAG_1)) {
            stream.writeString(chat_data);
        }
        stream.writeInt32(pts);
        stream.writeInt32(pts_count);
    }
}
