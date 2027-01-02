// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_payments_StarGifts_starGiftsNotModified extends TLGen_payments_StarGifts {
    public static final int constructor = 0xa388a368;

    @Override
    public String getName() {
        return "payments.starGiftsNotModified";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
