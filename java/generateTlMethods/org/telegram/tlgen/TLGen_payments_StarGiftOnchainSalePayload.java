// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_payments_StarGiftOnchainSalePayload extends TLObject {
    public static TLGen_payments_StarGiftOnchainSalePayload TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("payments.StarGiftOnchainSalePayload", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_payments_StarGiftOnchainSalePayload fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_payments_StarGiftOnchainSalePayload_starGiftOnchainFixedSalePayload.constructor:
                return new TLGen_payments_StarGiftOnchainSalePayload_starGiftOnchainFixedSalePayload();
            case TLGen_payments_StarGiftOnchainSalePayload_starGiftOnchainSalePayload.constructor:
                return new TLGen_payments_StarGiftOnchainSalePayload_starGiftOnchainSalePayload();
        }
        return null;
    }
}
