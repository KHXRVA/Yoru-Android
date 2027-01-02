// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_StarGiftUpgradePrice extends TLObject {
    public static final int constructor = 0x99ea331d;

    public int date;
    public long upgrade_stars;

    public static TLGen_StarGiftUpgradePrice TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_StarGiftUpgradePrice result = TLGen_StarGiftUpgradePrice.constructor != constructor ? null : new TLGen_StarGiftUpgradePrice();
        return TLdeserialize("starGiftUpgradePrice", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "starGiftUpgradePrice";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        date = stream.readInt32(exception);
        upgrade_stars = stream.readInt64(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(date);
        stream.writeInt64(upgrade_stars);
    }
}
