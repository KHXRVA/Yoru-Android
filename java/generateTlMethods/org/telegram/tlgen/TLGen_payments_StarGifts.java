// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_payments_StarGifts extends TLObject {
    public static TLGen_payments_StarGifts TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("payments.StarGifts", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_payments_StarGifts fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_payments_StarGifts_starGifts.constructor:
                return new TLGen_payments_StarGifts_starGifts();
            case TLGen_payments_StarGifts_starGiftsNotModified.constructor:
                return new TLGen_payments_StarGifts_starGiftsNotModified();
        }
        return null;
    }
}
