// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updateAiComposeTones extends TLGen_Update {
    public static final int constructor = 0x8c0f91fb;

    @Override
    public String getName() {
        return "updateAiComposeTones";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
