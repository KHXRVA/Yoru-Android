// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_InputStorePaymentPurpose extends TLObject {
    public static TLGen_InputStorePaymentPurpose TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("InputStorePaymentPurpose", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_InputStorePaymentPurpose fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_InputStorePaymentPurpose_inputStorePaymentAuthCode.constructor:
                return new TLGen_InputStorePaymentPurpose_inputStorePaymentAuthCode();
            case TLGen_InputStorePaymentPurpose_inputStorePaymentGiftPremium.constructor:
                return new TLGen_InputStorePaymentPurpose_inputStorePaymentGiftPremium();
            case TLGen_InputStorePaymentPurpose_inputStorePaymentPremiumGiftCode.constructor:
                return new TLGen_InputStorePaymentPurpose_inputStorePaymentPremiumGiftCode();
            case TLGen_InputStorePaymentPurpose_inputStorePaymentPremiumGiveaway.constructor:
                return new TLGen_InputStorePaymentPurpose_inputStorePaymentPremiumGiveaway();
            case TLGen_InputStorePaymentPurpose_inputStorePaymentPremiumSubscription.constructor:
                return new TLGen_InputStorePaymentPurpose_inputStorePaymentPremiumSubscription();
            case TLGen_InputStorePaymentPurpose_inputStorePaymentStarsGift.constructor:
                return new TLGen_InputStorePaymentPurpose_inputStorePaymentStarsGift();
            case TLGen_InputStorePaymentPurpose_inputStorePaymentStarsGiveaway.constructor:
                return new TLGen_InputStorePaymentPurpose_inputStorePaymentStarsGiveaway();
            case TLGen_InputStorePaymentPurpose_inputStorePaymentStarsTopup.constructor:
                return new TLGen_InputStorePaymentPurpose_inputStorePaymentStarsTopup();
            case TLGen_InputStorePaymentPurpose_inputStorePaymentStarsTopup_layer212.constructor:
                return new TLGen_InputStorePaymentPurpose_inputStorePaymentStarsTopup_layer212();
        }
        return null;
    }
}
