// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_payments_PaymentResult extends TLObject {
    public static TLGen_payments_PaymentResult TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("payments.PaymentResult", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_payments_PaymentResult fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_payments_PaymentResult_paymentResult.constructor:
                return new TLGen_payments_PaymentResult_paymentResult();
            case TLGen_payments_PaymentResult_paymentVerificationNeeded.constructor:
                return new TLGen_payments_PaymentResult_paymentVerificationNeeded();
        }
        return null;
    }
}
