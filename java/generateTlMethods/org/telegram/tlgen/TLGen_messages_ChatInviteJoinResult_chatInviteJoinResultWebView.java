// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_messages_ChatInviteJoinResult_chatInviteJoinResultWebView extends TLGen_messages_ChatInviteJoinResult {
    public static final int constructor = 0x61ca29d3;

    public long bot_id;
    public long query_id;
    public ArrayList<TLGen_User> users = new ArrayList<>();

    @Override
    public String getName() {
        return "messages.chatInviteJoinResultWebView";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        bot_id = stream.readInt64(exception);
        query_id = stream.readInt64(exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(bot_id);
        stream.writeInt64(query_id);
        Vector.serialize(stream, users);
    }
}
