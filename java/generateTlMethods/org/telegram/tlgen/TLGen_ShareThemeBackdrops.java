// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_ShareThemeBackdrops extends TLObject {
    public static TLGen_ShareThemeBackdrops TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("ShareThemeBackdrops", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_ShareThemeBackdrops fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_ShareThemeBackdrops_shareThemeBackdrops.constructor:
                return new TLGen_ShareThemeBackdrops_shareThemeBackdrops();
            case TLGen_ShareThemeBackdrops_shareThemeBackdropsNotModified.constructor:
                return new TLGen_ShareThemeBackdrops_shareThemeBackdropsNotModified();
        }
        return null;
    }
}
