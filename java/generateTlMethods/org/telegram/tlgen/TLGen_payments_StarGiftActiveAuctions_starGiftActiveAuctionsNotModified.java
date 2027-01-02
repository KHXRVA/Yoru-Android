// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_payments_StarGiftActiveAuctions_starGiftActiveAuctionsNotModified extends TLGen_payments_StarGiftActiveAuctions {
    public static final int constructor = 0xdb33dad0;

    @Override
    public String getName() {
        return "payments.starGiftActiveAuctionsNotModified";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
