// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_premium_MyBoosts extends TLObject {
    public static final int constructor = 0x9ae228e2;

    public ArrayList<TLGen_MyBoost> my_boosts = new ArrayList<>();
    public ArrayList<TLGen_Chat> chats = new ArrayList<>();
    public ArrayList<TLGen_User> users = new ArrayList<>();

    public static TLGen_premium_MyBoosts TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_premium_MyBoosts result = TLGen_premium_MyBoosts.constructor != constructor ? null : new TLGen_premium_MyBoosts();
        return TLdeserialize("premium.myBoosts", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "premium.myBoosts";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        my_boosts = Vector.deserialize(stream, TLGen_MyBoost::TLdeserialize, exception);
        chats = Vector.deserialize(stream, TLGen_Chat::TLdeserialize, exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        Vector.serialize(stream, my_boosts);
        Vector.serialize(stream, chats);
        Vector.serialize(stream, users);
    }
}
