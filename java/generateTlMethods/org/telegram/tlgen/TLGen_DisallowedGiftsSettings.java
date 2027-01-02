// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_DisallowedGiftsSettings extends TLObject {
    public static final int constructor = 0x71f276c4;

    private int flags;
    public boolean disallow_unlimited_stargifts;
    public boolean disallow_limited_stargifts;
    public boolean disallow_unique_stargifts;
    public boolean disallow_premium_gifts;
    public boolean disallow_stargifts_from_channels;

    public static TLGen_DisallowedGiftsSettings TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_DisallowedGiftsSettings result = TLGen_DisallowedGiftsSettings.constructor != constructor ? null : new TLGen_DisallowedGiftsSettings();
        return TLdeserialize("disallowedGiftsSettings", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "disallowedGiftsSettings";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        disallow_unlimited_stargifts = hasFlag(flags, FLAG_0);
        disallow_limited_stargifts = hasFlag(flags, FLAG_1);
        disallow_unique_stargifts = hasFlag(flags, FLAG_2);
        disallow_premium_gifts = hasFlag(flags, FLAG_3);
        disallow_stargifts_from_channels = hasFlag(flags, FLAG_4);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, disallow_unlimited_stargifts);
        flags = setFlag(flags, FLAG_1, disallow_limited_stargifts);
        flags = setFlag(flags, FLAG_2, disallow_unique_stargifts);
        flags = setFlag(flags, FLAG_3, disallow_premium_gifts);
        flags = setFlag(flags, FLAG_4, disallow_stargifts_from_channels);
        stream.writeInt32(flags);
    }
}
