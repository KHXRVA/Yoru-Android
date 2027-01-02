// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_bots_PopularAppBots extends TLObject {
    public static final int constructor = 0x1991b13b;

    private int flags;
    public String next_offset;
    public ArrayList<TLGen_User> users = new ArrayList<>();

    public static TLGen_bots_PopularAppBots TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_bots_PopularAppBots result = TLGen_bots_PopularAppBots.constructor != constructor ? null : new TLGen_bots_PopularAppBots();
        return TLdeserialize("bots.popularAppBots", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "bots.popularAppBots";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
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
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(next_offset);
        }
        Vector.serialize(stream, users);
    }
}
