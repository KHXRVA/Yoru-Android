// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_InputPaymentCredentials extends TLObject {
    public boolean save;
    public TLGen_DataJSON data;
    public String id;
    public byte[] tmp_password;

    public static TLGen_InputPaymentCredentials TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("InputPaymentCredentials", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_InputPaymentCredentials fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_InputPaymentCredentials_inputPaymentCredentials.constructor:
                return new TLGen_InputPaymentCredentials_inputPaymentCredentials();
            case TLGen_InputPaymentCredentials_inputPaymentCredentialsGooglePay.constructor:
                return new TLGen_InputPaymentCredentials_inputPaymentCredentialsGooglePay();
            case TLGen_InputPaymentCredentials_inputPaymentCredentialsSaved.constructor:
                return new TLGen_InputPaymentCredentials_inputPaymentCredentialsSaved();
        }
        return null;
    }
}
