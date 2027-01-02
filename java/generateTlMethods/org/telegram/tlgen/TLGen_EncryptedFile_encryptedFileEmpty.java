// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_EncryptedFile_encryptedFileEmpty extends TLGen_EncryptedFile {
    public static final int constructor = 0xc21f497e;

    @Override
    public String getName() {
        return "encryptedFileEmpty";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
