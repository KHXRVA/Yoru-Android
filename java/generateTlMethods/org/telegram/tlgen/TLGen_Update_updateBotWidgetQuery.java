// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.tl.TL_wallet;

public final class TLGen_Update_updateBotWidgetQuery extends TLGen_Update {
    public static final int constructor = 0xb373fe68;

    private int flags;
    public long query_id;
    public TLGen_WidgetQueryType query_type;
    public long user_id;
    public TLGen_Peer peer;
    public int msg_id;
    public long chat_instance;
    public String chat_type;
    public byte[] data;
    public long widget_id;
    public TL_wallet.card wallet_card;

    @Override
    public String getName() {
        return "updateBotWidgetQuery";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        query_id = stream.readInt64(exception);
        query_type = TLGen_WidgetQueryType.TLdeserialize(stream, stream.readInt32(exception), exception);
        user_id = stream.readInt64(exception);
        peer = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
        msg_id = stream.readInt32(exception);
        chat_instance = stream.readInt64(exception);
        chat_type = stream.readString(exception);
        data = stream.readByteArray(exception);
        if (hasFlag(flags, FLAG_0)) {
            widget_id = stream.readInt64(exception);
        }
        if (hasFlag(flags, FLAG_1)) {
            wallet_card = TL_wallet.card.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_1, wallet_card != null);
        stream.writeInt32(flags);
        stream.writeInt64(query_id);
        query_type.serializeToStream(stream);
        stream.writeInt64(user_id);
        peer.serializeToStream(stream);
        stream.writeInt32(msg_id);
        stream.writeInt64(chat_instance);
        stream.writeString(chat_type);
        stream.writeByteArray(data);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt64(widget_id);
        }
        if (hasFlag(flags, FLAG_1)) {
            wallet_card.serializeToStream(stream);
        }
    }
}
