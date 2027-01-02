// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_payments_SavedStarGifts extends TLObject {
    public static final int constructor = 0x95f389b1;

    public int flags;
    public int count;
    public boolean chat_notifications_enabled;
    public ArrayList<TLGen_SavedStarGift> gifts = new ArrayList<>();
    public String next_offset;
    public ArrayList<TLGen_Chat> chats = new ArrayList<>();
    public ArrayList<TLGen_User> users = new ArrayList<>();

    public static TLGen_payments_SavedStarGifts TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_payments_SavedStarGifts result = TLGen_payments_SavedStarGifts.constructor != constructor ? null : new TLGen_payments_SavedStarGifts();
        return TLdeserialize("payments.savedStarGifts", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "payments.savedStarGifts";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        count = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_1)) {
            chat_notifications_enabled = stream.readBool(exception);
        }
        gifts = Vector.deserialize(stream, TLGen_SavedStarGift::TLdeserialize, exception);
        if (hasFlag(flags, FLAG_0)) {
            next_offset = stream.readString(exception);
        }
        chats = Vector.deserialize(stream, TLGen_Chat::TLdeserialize, exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        stream.writeInt32(count);
        if (hasFlag(flags, FLAG_1)) {
            stream.writeBool(chat_notifications_enabled);
        }
        Vector.serialize(stream, gifts);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(next_offset);
        }
        Vector.serialize(stream, chats);
        Vector.serialize(stream, users);
    }
}
