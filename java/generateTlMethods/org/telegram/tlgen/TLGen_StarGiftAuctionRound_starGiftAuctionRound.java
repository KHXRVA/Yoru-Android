// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_StarGiftAuctionRound_starGiftAuctionRound extends TLGen_StarGiftAuctionRound {
    public static final int constructor = 0x3aae0528;

    @Override
    public String getName() {
        return "starGiftAuctionRound";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        num = stream.readInt32(exception);
        duration = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(num);
        stream.writeInt32(duration);
    }
}
