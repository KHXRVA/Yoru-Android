// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_payments_CheckCanSendGiftResult extends TLObject {
    public static TLGen_payments_CheckCanSendGiftResult TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("payments.CheckCanSendGiftResult", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_payments_CheckCanSendGiftResult fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_payments_CheckCanSendGiftResult_checkCanSendGiftResultFail.constructor:
                return new TLGen_payments_CheckCanSendGiftResult_checkCanSendGiftResultFail();
            case TLGen_payments_CheckCanSendGiftResult_checkCanSendGiftResultOk.constructor:
                return new TLGen_payments_CheckCanSendGiftResult_checkCanSendGiftResultOk();
        }
        return null;
    }
}
