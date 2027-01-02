// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_StarGiftAuctionRound extends TLObject {
    public int num;
    public int duration;
    public int extend_top;
    public int current_window;

    public static TLGen_StarGiftAuctionRound TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("StarGiftAuctionRound", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_StarGiftAuctionRound fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_StarGiftAuctionRound_starGiftAuctionRound.constructor:
                return new TLGen_StarGiftAuctionRound_starGiftAuctionRound();
            case TLGen_StarGiftAuctionRound_starGiftAuctionRoundExtendable.constructor:
                return new TLGen_StarGiftAuctionRound_starGiftAuctionRoundExtendable();
        }
        return null;
    }
}
