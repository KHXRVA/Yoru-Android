// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updateAttachMenuBots extends TLGen_Update {
    public static final int constructor = 0x17b7a20b;

    @Override
    public String getName() {
        return "updateAttachMenuBots";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
