// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_auth_SentCode extends TLObject {
    public TLGen_auth_SentCodeType type;
    public String phone_code_hash;
    public TLGen_auth_CodeType next_type;
    public int timeout;

    public static TLGen_auth_SentCode TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("auth.SentCode", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_auth_SentCode fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_auth_SentCode_sentCode.constructor:
                return new TLGen_auth_SentCode_sentCode();
            case TLGen_auth_SentCode_sentCodePaymentRequired.constructor:
                return new TLGen_auth_SentCode_sentCodePaymentRequired();
            case TLGen_auth_SentCode_sentCodeSuccess.constructor:
                return new TLGen_auth_SentCode_sentCodeSuccess();
        }
        return null;
    }
}
