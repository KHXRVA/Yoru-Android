// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_account_ChatThemes extends TLObject {
    public static TLGen_account_ChatThemes TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("account.ChatThemes", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_account_ChatThemes fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_account_ChatThemes_chatThemes.constructor:
                return new TLGen_account_ChatThemes_chatThemes();
            case TLGen_account_ChatThemes_chatThemesNotModified.constructor:
                return new TLGen_account_ChatThemes_chatThemesNotModified();
        }
        return null;
    }
}
