// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_SavedDialog_monoForumDialog extends TLGen_SavedDialog {
    public static final int constructor = 0x64407ea7;

    private int flags;
    public boolean unread_mark;
    public boolean nopaid_messages_exception;
    public TLGen_DraftMessage draft;

    @Override
    public String getName() {
        return "monoForumDialog";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        unread_mark = hasFlag(flags, FLAG_3);
        nopaid_messages_exception = hasFlag(flags, FLAG_4);
        peer = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
        top_message = stream.readInt32(exception);
        read_inbox_max_id = stream.readInt32(exception);
        read_outbox_max_id = stream.readInt32(exception);
        unread_count = stream.readInt32(exception);
        unread_reactions_count = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_1)) {
            draft = TLGen_DraftMessage.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_3, unread_mark);
        flags = setFlag(flags, FLAG_4, nopaid_messages_exception);
        flags = setFlag(flags, FLAG_1, draft != null);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
        stream.writeInt32(top_message);
        stream.writeInt32(read_inbox_max_id);
        stream.writeInt32(read_outbox_max_id);
        stream.writeInt32(unread_count);
        stream.writeInt32(unread_reactions_count);
        if (hasFlag(flags, FLAG_1)) {
            draft.serializeToStream(stream);
        }
    }
}
