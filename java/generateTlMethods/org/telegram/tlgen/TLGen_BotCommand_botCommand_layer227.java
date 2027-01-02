// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;

final class TLGen_BotCommand_botCommand_layer227 extends TLGen_BotCommand_botCommand {
    public static final int constructor = 0xc27ac8c7;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        command = stream.readString(exception);
        description = stream.readString(exception);
    }
}
