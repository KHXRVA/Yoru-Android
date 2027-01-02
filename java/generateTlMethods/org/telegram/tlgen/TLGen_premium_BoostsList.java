// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stories;

import java.util.ArrayList;

public final class TLGen_premium_BoostsList extends TLObject {
    public static final int constructor = 0x86f8613c;

    private int flags;
    public int count;
    public ArrayList<TL_stories.Boost> boosts = new ArrayList<>();
    public String next_offset;
    public ArrayList<TLGen_User> users = new ArrayList<>();

    public static TLGen_premium_BoostsList TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_premium_BoostsList result = TLGen_premium_BoostsList.constructor != constructor ? null : new TLGen_premium_BoostsList();
        return TLdeserialize("premium.boostsList", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "premium.boostsList";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        count = stream.readInt32(exception);
        boosts = Vector.deserialize(stream, TL_stories.Boost::TLdeserialize, exception);
        if (hasFlag(flags, FLAG_0)) {
            next_offset = stream.readString(exception);
        }
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, next_offset != null);
        stream.writeInt32(flags);
        stream.writeInt32(count);
        Vector.serialize(stream, boosts);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(next_offset);
        }
        Vector.serialize(stream, users);
    }
}
