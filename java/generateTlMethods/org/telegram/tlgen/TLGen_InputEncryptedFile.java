// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_InputEncryptedFile extends TLObject {
    public long id;
    public int parts;
    public int key_fingerprint;
    public String md5_checksum;

    public static TLGen_InputEncryptedFile TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("InputEncryptedFile", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_InputEncryptedFile fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_InputEncryptedFile_inputEncryptedFile.constructor:
                return new TLGen_InputEncryptedFile_inputEncryptedFile();
            case TLGen_InputEncryptedFile_inputEncryptedFileBigUploaded.constructor:
                return new TLGen_InputEncryptedFile_inputEncryptedFileBigUploaded();
            case TLGen_InputEncryptedFile_inputEncryptedFileEmpty.constructor:
                return new TLGen_InputEncryptedFile_inputEncryptedFileEmpty();
            case TLGen_InputEncryptedFile_inputEncryptedFileUploaded.constructor:
                return new TLGen_InputEncryptedFile_inputEncryptedFileUploaded();
        }
        return null;
    }
}
