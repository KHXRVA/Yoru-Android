// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;

final class TLGen_SecureFile_secureFile_layer142 extends TLGen_SecureFile_secureFile {
    public static final int constructor = 0xe0277a62;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        id = stream.readInt64(exception);
        access_hash = stream.readInt64(exception);
        size = stream.readInt32(exception);
        dc_id = stream.readInt32(exception);
        date = stream.readInt32(exception);
        file_hash = stream.readByteArray(exception);
        secret = stream.readByteArray(exception);
    }
}
