// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updateReadHistoryInbox extends TLGen_Update {
    public static final int constructor = 0x9e84bc99;

    private int flags;
    public int folder_id;
    public TLGen_Peer peer;
    public int top_msg_id;
    public int max_id;
    public int still_unread_count;
    public int pts;
    public int pts_count;

    @Override
    public String getName() {
        return "updateReadHistoryInbox";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_0)) {
            folder_id = stream.readInt32(exception);
        }
        peer = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
        if (hasFlag(flags, FLAG_1)) {
            top_msg_id = stream.readInt32(exception);
        }
        max_id = stream.readInt32(exception);
        still_unread_count = stream.readInt32(exception);
        pts = stream.readInt32(exception);
        pts_count = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt32(folder_id);
        }
        peer.serializeToStream(stream);
        if (hasFlag(flags, FLAG_1)) {
            stream.writeInt32(top_msg_id);
        }
        stream.writeInt32(max_id);
        stream.writeInt32(still_unread_count);
        stream.writeInt32(pts);
        stream.writeInt32(pts_count);
    }
}
