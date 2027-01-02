// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_InputFileLocation extends TLObject {
    public long id;
    public long access_hash;
    public byte[] file_reference;
    public String thumb_size;
    public long volume_id;
    public int local_id;
    public long secret;

    public static TLGen_InputFileLocation TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("InputFileLocation", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_InputFileLocation fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_InputFileLocation_inputDocumentFileLocation.constructor:
                return new TLGen_InputFileLocation_inputDocumentFileLocation();
            case TLGen_InputFileLocation_inputEncryptedFileLocation.constructor:
                return new TLGen_InputFileLocation_inputEncryptedFileLocation();
            case TLGen_InputFileLocation_inputFileLocation.constructor:
                return new TLGen_InputFileLocation_inputFileLocation();
            case TLGen_InputFileLocation_inputGroupCallStream.constructor:
                return new TLGen_InputFileLocation_inputGroupCallStream();
            case TLGen_InputFileLocation_inputPeerPhotoFileLocation.constructor:
                return new TLGen_InputFileLocation_inputPeerPhotoFileLocation();
            case TLGen_InputFileLocation_inputPhotoFileLocation.constructor:
                return new TLGen_InputFileLocation_inputPhotoFileLocation();
            case TLGen_InputFileLocation_inputSecureFileLocation.constructor:
                return new TLGen_InputFileLocation_inputSecureFileLocation();
            case TLGen_InputFileLocation_inputStickerSetThumb.constructor:
                return new TLGen_InputFileLocation_inputStickerSetThumb();
        }
        return null;
    }
}
