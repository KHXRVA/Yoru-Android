// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_InputPasskeyCredential extends TLObject {
    public static final int constructor = 0x3c27b78f;

    public String id;
    public String raw_id;
    public TLGen_InputPasskeyResponse response;

    public static TLGen_InputPasskeyCredential TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_InputPasskeyCredential result = TLGen_InputPasskeyCredential.constructor != constructor ? null : new TLGen_InputPasskeyCredential();
        return TLdeserialize("inputPasskeyCredentialPublicKey", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "inputPasskeyCredentialPublicKey";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        id = stream.readString(exception);
        raw_id = stream.readString(exception);
        response = TLGen_InputPasskeyResponse.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(id);
        stream.writeString(raw_id);
        response.serializeToStream(stream);
    }
}
