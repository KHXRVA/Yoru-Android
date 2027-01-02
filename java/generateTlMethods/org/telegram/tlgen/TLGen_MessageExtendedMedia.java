// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_MessageExtendedMedia extends TLObject {
    public String attachPath;
    public float downloadProgress;
    public float uploadProgress;

    public static TLGen_MessageExtendedMedia TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("MessageExtendedMedia", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_MessageExtendedMedia fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_MessageExtendedMedia_messageExtendedMedia.constructor:
                return new TLGen_MessageExtendedMedia_messageExtendedMedia();
            case TLGen_MessageExtendedMedia_messageExtendedMediaPreview.constructor:
                return new TLGen_MessageExtendedMedia_messageExtendedMediaPreview();
        }
        return null;
    }
}
