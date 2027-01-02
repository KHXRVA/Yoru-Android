// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_InputPaymentCredentials_inputPaymentCredentialsGooglePay extends TLGen_InputPaymentCredentials {
    public static final int constructor = 0x8ac32801;

    public TLGen_DataJSON payment_token;

    @Override
    public String getName() {
        return "inputPaymentCredentialsGooglePay";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        payment_token = TLGen_DataJSON.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        payment_token.serializeToStream(stream);
    }
}
