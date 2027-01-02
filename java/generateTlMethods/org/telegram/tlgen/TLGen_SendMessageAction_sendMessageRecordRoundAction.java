// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_SendMessageAction_sendMessageRecordRoundAction extends TLGen_SendMessageAction {
    public static final int constructor = 0x88f27fbc;

    @Override
    public String getName() {
        return "sendMessageRecordRoundAction";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
