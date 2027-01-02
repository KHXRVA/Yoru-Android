// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_MessageAction_messageActionNoPaidMessagesTokenUsed extends TLGen_MessageAction {
    public static final int constructor = 0xc1d2f1c6;

    @Override
    public String getName() {
        return "messageActionNoPaidMessagesTokenUsed";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
