// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_InputPhoto extends TLObject {
    public long id;
    public long access_hash;
    public byte[] file_reference;

    public static TLGen_InputPhoto TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("InputPhoto", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_InputPhoto fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_InputPhoto_inputPhoto.constructor:
                return new TLGen_InputPhoto_inputPhoto();
            case TLGen_InputPhoto_inputPhotoEmpty.constructor:
                return new TLGen_InputPhoto_inputPhotoEmpty();
        }
        return null;
    }
}
