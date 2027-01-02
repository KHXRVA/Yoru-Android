// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_PrepaidGiveaway extends TLObject {
    public long id;
    public int quantity;

    public static TLGen_PrepaidGiveaway TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("PrepaidGiveaway", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_PrepaidGiveaway fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_PrepaidGiveaway_prepaidGiveaway.constructor:
                return new TLGen_PrepaidGiveaway_prepaidGiveaway();
            case TLGen_PrepaidGiveaway_prepaidStarsGiveaway.constructor:
                return new TLGen_PrepaidGiveaway_prepaidStarsGiveaway();
        }
        return null;
    }
}
