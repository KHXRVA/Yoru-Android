// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updateGroupCallEncryptedMessage extends TLGen_Update {
    public static final int constructor = 0xc957a766;

    public TLGen_InputGroupCall call;
    public TLGen_Peer from_id;
    public byte[] encrypted_message;

    @Override
    public String getName() {
        return "updateGroupCallEncryptedMessage";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        call = TLGen_InputGroupCall.TLdeserialize(stream, stream.readInt32(exception), exception);
        from_id = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
        encrypted_message = stream.readByteArray(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        call.serializeToStream(stream);
        from_id.serializeToStream(stream);
        stream.writeByteArray(encrypted_message);
    }
}
