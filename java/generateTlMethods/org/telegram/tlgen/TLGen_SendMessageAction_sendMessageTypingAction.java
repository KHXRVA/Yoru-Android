// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_SendMessageAction_sendMessageTypingAction extends TLGen_SendMessageAction {
    public static final int constructor = 0x16bf744e;

    @Override
    public String getName() {
        return "sendMessageTypingAction";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
