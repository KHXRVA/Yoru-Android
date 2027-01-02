// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_fragment_CollectibleInfo extends TLObject {
    public static final int constructor = 0x6269af9f;

    private int flags;
    public boolean bot_allowed;
    public boolean is_assigned_to_my_wallet;
    public TLGen_ShareThemeBackdropOption backdrop;
    public TLGen_Peer assigned_to;
    public String owner_address;
    public int purchase_date;
    public String currency;
    public long amount;
    public String crypto_currency;
    public long crypto_amount;
    public String url;
    public ArrayList<TLGen_Chat> chats = new ArrayList<>();
    public ArrayList<TLGen_User> users = new ArrayList<>();

    public static TLGen_fragment_CollectibleInfo TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_fragment_CollectibleInfo result = TLGen_fragment_CollectibleInfo.constructor != constructor ? null : new TLGen_fragment_CollectibleInfo();
        return TLdeserialize("fragment.collectibleInfo", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "fragment.collectibleInfo";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        bot_allowed = hasFlag(flags, FLAG_0);
        is_assigned_to_my_wallet = hasFlag(flags, FLAG_4);
        if (hasFlag(flags, FLAG_1)) {
            backdrop = TLGen_ShareThemeBackdropOption.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_2)) {
            assigned_to = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_3)) {
            owner_address = stream.readString(exception);
        }
        purchase_date = stream.readInt32(exception);
        currency = stream.readString(exception);
        amount = stream.readInt64(exception);
        crypto_currency = stream.readString(exception);
        crypto_amount = stream.readInt64(exception);
        url = stream.readString(exception);
        chats = Vector.deserialize(stream, TLGen_Chat::TLdeserialize, exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, bot_allowed);
        flags = setFlag(flags, FLAG_4, is_assigned_to_my_wallet);
        flags = setFlag(flags, FLAG_1, backdrop != null);
        flags = setFlag(flags, FLAG_2, assigned_to != null);
        flags = setFlag(flags, FLAG_3, owner_address != null);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_1)) {
            backdrop.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_2)) {
            assigned_to.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_3)) {
            stream.writeString(owner_address);
        }
        stream.writeInt32(purchase_date);
        stream.writeString(currency);
        stream.writeInt64(amount);
        stream.writeString(crypto_currency);
        stream.writeInt64(crypto_amount);
        stream.writeString(url);
        Vector.serialize(stream, chats);
        Vector.serialize(stream, users);
    }
}
