// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_InputStarGiftAuction extends TLObject {
    public static TLGen_InputStarGiftAuction TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("InputStarGiftAuction", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_InputStarGiftAuction fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_InputStarGiftAuction_inputStarGiftAuction.constructor:
                return new TLGen_InputStarGiftAuction_inputStarGiftAuction();
            case TLGen_InputStarGiftAuction_inputStarGiftAuctionSlug.constructor:
                return new TLGen_InputStarGiftAuction_inputStarGiftAuctionSlug();
        }
        return null;
    }
}
