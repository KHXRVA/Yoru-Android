// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;

final class TLGen_EncryptedFile_encryptedFile_layer142 extends TLGen_EncryptedFile_encryptedFile {
    public static final int constructor = 0x4a70994c;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        id = stream.readInt64(exception);
        access_hash = stream.readInt64(exception);
        size = stream.readInt32(exception);
        dc_id = stream.readInt32(exception);
        key_fingerprint = stream.readInt32(exception);
    }
}
