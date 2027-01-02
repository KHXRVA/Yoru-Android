// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_InputPaymentCredentials_inputPaymentCredentialsSaved extends TLGen_InputPaymentCredentials {
    public static final int constructor = 0xc10eb2cf;

    @Override
    public String getName() {
        return "inputPaymentCredentialsSaved";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        id = stream.readString(exception);
        tmp_password = stream.readByteArray(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(id);
        stream.writeByteArray(tmp_password);
    }
}
