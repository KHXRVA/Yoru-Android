// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_BotCommand extends TLObject {
    public boolean ephemeral;
    public String command;
    public String description;

    public static TLGen_BotCommand TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("BotCommand", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_BotCommand fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_BotCommand_botCommand.constructor:
                return new TLGen_BotCommand_botCommand();
            case TLGen_BotCommand_botCommand_layer227.constructor:
                return new TLGen_BotCommand_botCommand_layer227();
        }
        return null;
    }
}
