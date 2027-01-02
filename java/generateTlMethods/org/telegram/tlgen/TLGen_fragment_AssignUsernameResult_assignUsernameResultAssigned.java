// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_fragment_AssignUsernameResult_assignUsernameResultAssigned extends TLGen_fragment_AssignUsernameResult {
    public static final int constructor = 0x5097fa34;

    @Override
    public String getName() {
        return "fragment.assignUsernameResultAssigned";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
