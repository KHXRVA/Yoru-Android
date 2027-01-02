// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_account_ResetPasswordResult extends TLObject {
    public static TLGen_account_ResetPasswordResult TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("account.ResetPasswordResult", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_account_ResetPasswordResult fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_account_ResetPasswordResult_resetPasswordFailedWait.constructor:
                return new TLGen_account_ResetPasswordResult_resetPasswordFailedWait();
            case TLGen_account_ResetPasswordResult_resetPasswordOk.constructor:
                return new TLGen_account_ResetPasswordResult_resetPasswordOk();
            case TLGen_account_ResetPasswordResult_resetPasswordRequestedWait.constructor:
                return new TLGen_account_ResetPasswordResult_resetPasswordRequestedWait();
        }
        return null;
    }
}
