// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_SendMessageAction_sendMessageChooseStickerAction extends TLGen_SendMessageAction {
    public static final int constructor = 0xb05ac6b1;

    @Override
    public String getName() {
        return "sendMessageChooseStickerAction";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
