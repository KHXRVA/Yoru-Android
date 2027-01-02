// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_InputEncryptedFile_inputEncryptedFileEmpty extends TLGen_InputEncryptedFile {
    public static final int constructor = 0x1837c364;

    @Override
    public String getName() {
        return "inputEncryptedFileEmpty";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
