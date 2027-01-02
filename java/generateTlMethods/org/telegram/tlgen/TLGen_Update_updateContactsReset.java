// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updateContactsReset extends TLGen_Update {
    public static final int constructor = 0x7084a7be;

    @Override
    public String getName() {
        return "updateContactsReset";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
