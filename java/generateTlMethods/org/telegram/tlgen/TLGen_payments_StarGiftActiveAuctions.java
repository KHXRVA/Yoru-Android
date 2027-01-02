// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_payments_StarGiftActiveAuctions extends TLObject {
    public static TLGen_payments_StarGiftActiveAuctions TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("payments.StarGiftActiveAuctions", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_payments_StarGiftActiveAuctions fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_payments_StarGiftActiveAuctions_starGiftActiveAuctions.constructor:
                return new TLGen_payments_StarGiftActiveAuctions_starGiftActiveAuctions();
            case TLGen_payments_StarGiftActiveAuctions_starGiftActiveAuctionsNotModified.constructor:
                return new TLGen_payments_StarGiftActiveAuctions_starGiftActiveAuctionsNotModified();
        }
        return null;
    }
}
