// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_StarsGiveawayWinnersOption extends TLObject {
    public static final int constructor = 0x54236209;

    private int flags;
    public boolean isDefault;
    public int users;
    public long per_user_stars;

    public static TLGen_StarsGiveawayWinnersOption TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_StarsGiveawayWinnersOption result = TLGen_StarsGiveawayWinnersOption.constructor != constructor ? null : new TLGen_StarsGiveawayWinnersOption();
        return TLdeserialize("starsGiveawayWinnersOption", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "starsGiveawayWinnersOption";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        isDefault = hasFlag(flags, FLAG_0);
        users = stream.readInt32(exception);
        per_user_stars = stream.readInt64(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, isDefault);
        stream.writeInt32(flags);
        stream.writeInt32(users);
        stream.writeInt64(per_user_stars);
    }
}
