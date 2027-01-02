// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_SendMessageAction_sendMessageCancelAction extends TLGen_SendMessageAction {
    public static final int constructor = 0xfd5ec8f5;

    @Override
    public String getName() {
        return "sendMessageCancelAction";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
