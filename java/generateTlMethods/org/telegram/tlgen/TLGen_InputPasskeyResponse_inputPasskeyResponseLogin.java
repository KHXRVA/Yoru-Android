// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_InputPasskeyResponse_inputPasskeyResponseLogin extends TLGen_InputPasskeyResponse {
    public static final int constructor = 0xc31fc14a;

    public TLGen_DataJSON client_data;
    public byte[] authenticator_data;
    public byte[] signature;
    public String user_handle;

    @Override
    public String getName() {
        return "inputPasskeyResponseLogin";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        client_data = TLGen_DataJSON.TLdeserialize(stream, stream.readInt32(exception), exception);
        authenticator_data = stream.readByteArray(exception);
        signature = stream.readByteArray(exception);
        user_handle = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        client_data.serializeToStream(stream);
        stream.writeByteArray(authenticator_data);
        stream.writeByteArray(signature);
        stream.writeString(user_handle);
    }
}
