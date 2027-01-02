// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_SendMessageAction_sendMessageChooseContactAction extends TLGen_SendMessageAction {
    public static final int constructor = 0x628cbc6f;

    @Override
    public String getName() {
        return "sendMessageChooseContactAction";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
