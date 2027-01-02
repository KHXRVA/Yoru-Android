// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_auth_SentCodeType extends TLObject {
    public String url;
    public int length;
    public String pattern;
    public String prefix;
    public boolean google_signin_allowed;
    public String email_pattern;
    public int next_phone_login_date;
    public byte[] nonce;
    public int reset_available_period;
    public int reset_pending_date;
    public String beginning;
    public boolean verifiedFirebase;

    public static TLGen_auth_SentCodeType TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("auth.SentCodeType", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_auth_SentCodeType fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_auth_SentCodeType_sentCodeTypeApp.constructor:
                return new TLGen_auth_SentCodeType_sentCodeTypeApp();
            case TLGen_auth_SentCodeType_sentCodeTypeCall.constructor:
                return new TLGen_auth_SentCodeType_sentCodeTypeCall();
            case TLGen_auth_SentCodeType_sentCodeTypeEmailCode.constructor:
                return new TLGen_auth_SentCodeType_sentCodeTypeEmailCode();
            case TLGen_auth_SentCodeType_sentCodeTypeFirebaseSms.constructor:
                return new TLGen_auth_SentCodeType_sentCodeTypeFirebaseSms();
            case TLGen_auth_SentCodeType_sentCodeTypeFlashCall.constructor:
                return new TLGen_auth_SentCodeType_sentCodeTypeFlashCall();
            case TLGen_auth_SentCodeType_sentCodeTypeFragmentSms.constructor:
                return new TLGen_auth_SentCodeType_sentCodeTypeFragmentSms();
            case TLGen_auth_SentCodeType_sentCodeTypeMissedCall.constructor:
                return new TLGen_auth_SentCodeType_sentCodeTypeMissedCall();
            case TLGen_auth_SentCodeType_sentCodeTypeSetUpEmailRequired.constructor:
                return new TLGen_auth_SentCodeType_sentCodeTypeSetUpEmailRequired();
            case TLGen_auth_SentCodeType_sentCodeTypeSms.constructor:
                return new TLGen_auth_SentCodeType_sentCodeTypeSms();
            case TLGen_auth_SentCodeType_sentCodeTypeSmsPhrase.constructor:
                return new TLGen_auth_SentCodeType_sentCodeTypeSmsPhrase();
            case TLGen_auth_SentCodeType_sentCodeTypeSmsWord.constructor:
                return new TLGen_auth_SentCodeType_sentCodeTypeSmsWord();
        }
        return null;
    }
}
