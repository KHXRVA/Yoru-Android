// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Updates_updatesTooLong extends TLGen_Updates {
    public static final int constructor = 0xe317af7e;

    @Override
    public String getName() {
        return "updatesTooLong";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
