// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_account_Themes extends TLObject {
    public static TLGen_account_Themes TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("account.Themes", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_account_Themes fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_account_Themes_themes.constructor:
                return new TLGen_account_Themes_themes();
            case TLGen_account_Themes_themesNotModified.constructor:
                return new TLGen_account_Themes_themesNotModified();
        }
        return null;
    }
}
