// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_InputChatPhoto extends TLObject {
    public static TLGen_InputChatPhoto TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("InputChatPhoto", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_InputChatPhoto fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_InputChatPhoto_inputChatPhoto.constructor:
                return new TLGen_InputChatPhoto_inputChatPhoto();
            case TLGen_InputChatPhoto_inputChatPhotoEmpty.constructor:
                return new TLGen_InputChatPhoto_inputChatPhotoEmpty();
            case TLGen_InputChatPhoto_inputChatUploadedPhoto.constructor:
                return new TLGen_InputChatPhoto_inputChatUploadedPhoto();
        }
        return null;
    }
}
