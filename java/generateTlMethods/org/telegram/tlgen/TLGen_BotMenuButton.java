// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_BotMenuButton extends TLObject {
    public static TLGen_BotMenuButton TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("BotMenuButton", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_BotMenuButton fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_BotMenuButton_botMenuButton.constructor:
                return new TLGen_BotMenuButton_botMenuButton();
            case TLGen_BotMenuButton_botMenuButtonCommands.constructor:
                return new TLGen_BotMenuButton_botMenuButtonCommands();
            case TLGen_BotMenuButton_botMenuButtonDefault.constructor:
                return new TLGen_BotMenuButton_botMenuButtonDefault();
        }
        return null;
    }
}
