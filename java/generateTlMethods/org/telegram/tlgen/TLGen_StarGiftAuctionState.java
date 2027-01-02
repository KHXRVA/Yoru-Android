// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_StarGiftAuctionState extends TLObject {
    public static TLGen_StarGiftAuctionState TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("StarGiftAuctionState", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_StarGiftAuctionState fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_StarGiftAuctionState_starGiftAuctionState.constructor:
                return new TLGen_StarGiftAuctionState_starGiftAuctionState();
            case TLGen_StarGiftAuctionState_starGiftAuctionStateFinished.constructor:
                return new TLGen_StarGiftAuctionState_starGiftAuctionStateFinished();
            case TLGen_StarGiftAuctionState_starGiftAuctionStateNotModified.constructor:
                return new TLGen_StarGiftAuctionState_starGiftAuctionStateNotModified();
        }
        return null;
    }
}
