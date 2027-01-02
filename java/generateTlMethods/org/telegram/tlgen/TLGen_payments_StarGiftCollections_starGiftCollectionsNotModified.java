// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_payments_StarGiftCollections_starGiftCollectionsNotModified extends TLGen_payments_StarGiftCollections {
    public static final int constructor = 0xa0ba4f17;

    @Override
    public String getName() {
        return "payments.starGiftCollectionsNotModified";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
