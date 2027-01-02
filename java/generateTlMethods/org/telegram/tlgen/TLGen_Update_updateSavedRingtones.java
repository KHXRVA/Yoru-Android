// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updateSavedRingtones extends TLGen_Update {
    public static final int constructor = 0x74d8be99;

    @Override
    public String getName() {
        return "updateSavedRingtones";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
