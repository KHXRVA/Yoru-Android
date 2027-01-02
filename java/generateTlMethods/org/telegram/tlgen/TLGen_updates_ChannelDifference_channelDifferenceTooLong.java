// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_updates_ChannelDifference_channelDifferenceTooLong extends TLGen_updates_ChannelDifference {
    public static final int constructor = 0x15b37781;

    public ArrayList<TLRPC.ForumTopic> topics;
    public TLGen_Dialog dialog;

    @Override
    public String getName() {
        return "updates.channelDifferenceTooLong";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        isFinal = hasFlag(flags, FLAG_0);
        if (hasFlag(flags, FLAG_1)) {
            timeout = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_2)) {
            topics = Vector.deserialize(stream, TLRPC.ForumTopic::TLdeserialize, exception);
        }
        dialog = TLGen_Dialog.TLdeserialize(stream, stream.readInt32(exception), exception);
        messages = Vector.deserialize(stream, TLRPC.Message::TLdeserialize, exception);
        chats = Vector.deserialize(stream, TLGen_Chat::TLdeserialize, exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, isFinal);
        flags = setFlag(flags, FLAG_2, topics != null);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_1)) {
            stream.writeInt32(timeout);
        }
        if (hasFlag(flags, FLAG_2)) {
            Vector.serialize(stream, topics);
        }
        dialog.serializeToStream(stream);
        Vector.serialize(stream, messages);
        Vector.serialize(stream, chats);
        Vector.serialize(stream, users);
    }
}
