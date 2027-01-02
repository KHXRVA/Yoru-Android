// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public class TLGen_Dialog_dialog extends TLGen_Dialog {
    public static final int constructor = 0xfc89f7f3;

    @Override
    public String getName() {
        return "dialog";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        pinned = hasFlag(flags, FLAG_2);
        unread_mark = hasFlag(flags, FLAG_3);
        view_forum_as_messages = hasFlag(flags, FLAG_6);
        spam = hasFlag(flags, FLAG_7);
        peer = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
        top_message = stream.readInt32(exception);
        read_inbox_max_id = stream.readInt32(exception);
        read_outbox_max_id = stream.readInt32(exception);
        unread_count = stream.readInt32(exception);
        unread_mentions_count = stream.readInt32(exception);
        unread_reactions_count = stream.readInt32(exception);
        unread_poll_votes_count = stream.readInt32(exception);
        notify_settings = TLGen_PeerNotifySettings.TLdeserialize(stream, stream.readInt32(exception), exception);
        if (hasFlag(flags, FLAG_0)) {
            pts = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_1)) {
            draft = TLGen_DraftMessage.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_4)) {
            folder_id = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_5)) {
            ttl_period = stream.readInt32(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_2, pinned);
        flags = setFlag(flags, FLAG_3, unread_mark);
        flags = setFlag(flags, FLAG_6, view_forum_as_messages);
        flags = setFlag(flags, FLAG_7, spam);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
        stream.writeInt32(top_message);
        stream.writeInt32(read_inbox_max_id);
        stream.writeInt32(read_outbox_max_id);
        stream.writeInt32(unread_count);
        stream.writeInt32(unread_mentions_count);
        stream.writeInt32(unread_reactions_count);
        stream.writeInt32(unread_poll_votes_count);
        notify_settings.serializeToStream(stream);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt32(pts);
        }
        if (hasFlag(flags, FLAG_1)) {
            draft.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_4)) {
            stream.writeInt32(folder_id);
        }
        if (hasFlag(flags, FLAG_5)) {
            stream.writeInt32(ttl_period);
        }
    }
}
