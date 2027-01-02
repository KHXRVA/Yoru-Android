// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_SendMessageAction_sendMessageGamePlayAction extends TLGen_SendMessageAction {
    public static final int constructor = 0xdd6a8f48;

    @Override
    public String getName() {
        return "sendMessageGamePlayAction";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
