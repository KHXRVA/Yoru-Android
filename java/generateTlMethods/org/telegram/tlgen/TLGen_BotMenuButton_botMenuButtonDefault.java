// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_BotMenuButton_botMenuButtonDefault extends TLGen_BotMenuButton {
    public static final int constructor = 0x7533a588;

    @Override
    public String getName() {
        return "botMenuButtonDefault";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
