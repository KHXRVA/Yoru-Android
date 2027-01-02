// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_payments_StarGiftCollections extends TLObject {
    public static TLGen_payments_StarGiftCollections TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("payments.StarGiftCollections", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_payments_StarGiftCollections fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_payments_StarGiftCollections_starGiftCollections.constructor:
                return new TLGen_payments_StarGiftCollections_starGiftCollections();
            case TLGen_payments_StarGiftCollections_starGiftCollectionsNotModified.constructor:
                return new TLGen_payments_StarGiftCollections_starGiftCollectionsNotModified();
        }
        return null;
    }
}
