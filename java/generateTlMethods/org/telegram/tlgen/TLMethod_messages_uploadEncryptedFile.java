// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_uploadEncryptedFile extends TLMethod<TLGen_EncryptedFile> {
    public static final int constructor = 0x5057c497;

    public TLGen_InputEncryptedChat peer;
    public TLGen_InputEncryptedFile file;

    @Override
    public String getName() {
        return "messages.uploadEncryptedFile";
    }

    @Override
    public TLGen_EncryptedFile deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_EncryptedFile.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
        file.serializeToStream(stream);
    }
}
