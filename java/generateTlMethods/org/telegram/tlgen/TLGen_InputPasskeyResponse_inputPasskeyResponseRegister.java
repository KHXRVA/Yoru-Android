// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_InputPasskeyResponse_inputPasskeyResponseRegister extends TLGen_InputPasskeyResponse {
    public static final int constructor = 0x3e63935c;

    public TLGen_DataJSON client_data;
    public byte[] attestation_object;

    @Override
    public String getName() {
        return "inputPasskeyResponseRegister";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        client_data = TLGen_DataJSON.TLdeserialize(stream, stream.readInt32(exception), exception);
        attestation_object = stream.readByteArray(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        client_data.serializeToStream(stream);
        stream.writeByteArray(attestation_object);
    }
}
