// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_BotApp_botAppNotModified extends TLGen_BotApp {
    public static final int constructor = 0x5da674b7;

    @Override
    public String getName() {
        return "botAppNotModified";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
