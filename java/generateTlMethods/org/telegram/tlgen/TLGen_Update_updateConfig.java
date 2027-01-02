// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updateConfig extends TLGen_Update {
    public static final int constructor = 0xa229dd06;

    @Override
    public String getName() {
        return "updateConfig";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
