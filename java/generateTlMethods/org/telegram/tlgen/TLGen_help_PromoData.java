// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

public abstract class TLGen_help_PromoData extends TLObject {
    public static TLGen_help_PromoData TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("help.PromoData", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_help_PromoData fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_help_PromoData_promoData.constructor:
                return new TLGen_help_PromoData_promoData();
            case TLRPC.TL_help_promoData_layer202.constructor:
                return new TLRPC.TL_help_promoData_layer202();
            case TLGen_help_PromoData_promoDataEmpty.constructor:
                return new TLGen_help_PromoData_promoDataEmpty();
        }
        return null;
    }
}
