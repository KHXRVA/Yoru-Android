// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_DialogFilter_dialogFilterDefault extends TLGen_DialogFilter {
    public static final int constructor = 0x363293ae;

    @Override
    public String getName() {
        return "dialogFilterDefault";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
