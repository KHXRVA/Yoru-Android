// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.tl.TL_wallet;

public final class TLGen_Update_updateBotProfileWidgetQuery extends TLGen_Update {
    public static final int constructor = 0xa9e0f526;

    private int flags;
    public long query_id;
    public TLGen_WidgetQueryType query_type;
    public long user_id;
    public byte[] data;
    public TL_wallet.card wallet_card;

    @Override
    public String getName() {
        return "updateBotProfileWidgetQuery";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        query_id = stream.readInt64(exception);
        query_type = TLGen_WidgetQueryType.TLdeserialize(stream, stream.readInt32(exception), exception);
        user_id = stream.readInt64(exception);
        data = stream.readByteArray(exception);
        if (hasFlag(flags, FLAG_0)) {
            wallet_card = TL_wallet.card.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, wallet_card != null);
        stream.writeInt32(flags);
        stream.writeInt64(query_id);
        query_type.serializeToStream(stream);
        stream.writeInt64(user_id);
        stream.writeByteArray(data);
        if (hasFlag(flags, FLAG_0)) {
            wallet_card.serializeToStream(stream);
        }
    }
}
