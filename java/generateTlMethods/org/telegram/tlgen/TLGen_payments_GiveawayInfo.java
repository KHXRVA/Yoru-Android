// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

public abstract class TLGen_payments_GiveawayInfo extends TLObject {
    public static TLGen_payments_GiveawayInfo TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("payments.GiveawayInfo", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_payments_GiveawayInfo fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_payments_GiveawayInfo_giveawayInfo.constructor:
                return new TLGen_payments_GiveawayInfo_giveawayInfo();
            case TLGen_payments_GiveawayInfo_giveawayInfoResults.constructor:
                return new TLGen_payments_GiveawayInfo_giveawayInfoResults();
            case TLRPC.TL_payments_giveawayInfoResults_layer186.constructor:
                return new TLRPC.TL_payments_giveawayInfoResults_layer186();
        }
        return null;
    }
}
