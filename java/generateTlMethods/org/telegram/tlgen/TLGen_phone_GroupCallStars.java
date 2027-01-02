// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_phone;

import java.util.ArrayList;

public final class TLGen_phone_GroupCallStars extends TLObject {
    public static final int constructor = 0x9d1dbd26;

    public long total_stars;
    public ArrayList<TL_phone.groupCallDonor> top_donors = new ArrayList<>();
    public ArrayList<TLGen_Chat> chats = new ArrayList<>();
    public ArrayList<TLGen_User> users = new ArrayList<>();

    public static TLGen_phone_GroupCallStars TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_phone_GroupCallStars result = TLGen_phone_GroupCallStars.constructor != constructor ? null : new TLGen_phone_GroupCallStars();
        return TLdeserialize("phone.groupCallStars", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "phone.groupCallStars";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        total_stars = stream.readInt64(exception);
        top_donors = Vector.deserialize(stream, TL_phone.groupCallDonor::TLdeserialize, exception);
        chats = Vector.deserialize(stream, TLGen_Chat::TLdeserialize, exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(total_stars);
        Vector.serialize(stream, top_donors);
        Vector.serialize(stream, chats);
        Vector.serialize(stream, users);
    }
}
