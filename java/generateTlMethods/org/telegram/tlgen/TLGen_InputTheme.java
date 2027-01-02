// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_InputTheme extends TLObject {
    public static TLGen_InputTheme TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("InputTheme", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_InputTheme fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_InputTheme_inputTheme.constructor:
                return new TLGen_InputTheme_inputTheme();
            case TLGen_InputTheme_inputThemeSlug.constructor:
                return new TLGen_InputTheme_inputThemeSlug();
        }
        return null;
    }
}
