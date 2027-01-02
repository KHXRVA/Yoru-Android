// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_EncryptedFile extends TLObject {
    public long id;
    public long access_hash;
    public long size;
    public int dc_id;
    public int key_fingerprint;

    public static TLGen_EncryptedFile TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("EncryptedFile", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_EncryptedFile fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_EncryptedFile_encryptedFile.constructor:
                return new TLGen_EncryptedFile_encryptedFile();
            case TLGen_EncryptedFile_encryptedFile_layer142.constructor:
                return new TLGen_EncryptedFile_encryptedFile_layer142();
            case TLGen_EncryptedFile_encryptedFileEmpty.constructor:
                return new TLGen_EncryptedFile_encryptedFileEmpty();
        }
        return null;
    }
}
