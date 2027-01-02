// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_AttachMenuBots_attachMenuBotsNotModified extends TLGen_AttachMenuBots {
    public static final int constructor = 0xf1d88a5c;

    @Override
    public String getName() {
        return "attachMenuBotsNotModified";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
