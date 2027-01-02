// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_messages_PreparedInlineMessage extends TLObject {
    public static final int constructor = 0xff57708d;

    public long query_id;
    public TLGen_BotInlineResult result;
    public ArrayList<TLGen_InlineQueryPeerType> peer_types = new ArrayList<>();
    public int cache_time;
    public ArrayList<TLGen_User> users = new ArrayList<>();

    public static TLGen_messages_PreparedInlineMessage TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_messages_PreparedInlineMessage result = TLGen_messages_PreparedInlineMessage.constructor != constructor ? null : new TLGen_messages_PreparedInlineMessage();
        return TLdeserialize("messages.preparedInlineMessage", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "messages.preparedInlineMessage";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        query_id = stream.readInt64(exception);
        result = TLGen_BotInlineResult.TLdeserialize(stream, stream.readInt32(exception), exception);
        peer_types = Vector.deserializeEnum(stream, TLGen_InlineQueryPeerType::TLdeserialize, exception);
        cache_time = stream.readInt32(exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(query_id);
        result.serializeToStream(stream);
        Vector.serializeEnum(stream, peer_types);
        stream.writeInt32(cache_time);
        Vector.serialize(stream, users);
    }
}
