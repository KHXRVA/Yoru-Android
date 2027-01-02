// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_StarGiftAuctionState_starGiftAuctionStateNotModified extends TLGen_StarGiftAuctionState {
    public static final int constructor = 0xfe333952;

    @Override
    public String getName() {
        return "starGiftAuctionStateNotModified";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
