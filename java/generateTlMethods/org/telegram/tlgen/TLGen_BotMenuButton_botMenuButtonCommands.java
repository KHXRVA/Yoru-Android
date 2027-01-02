// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_BotMenuButton_botMenuButtonCommands extends TLGen_BotMenuButton {
    public static final int constructor = 0x4258c205;

    @Override
    public String getName() {
        return "botMenuButtonCommands";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
