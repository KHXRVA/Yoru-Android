// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_SecureFile_secureFileEmpty extends TLGen_SecureFile {
    public static final int constructor = 0x64199744;

    @Override
    public String getName() {
        return "secureFileEmpty";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
