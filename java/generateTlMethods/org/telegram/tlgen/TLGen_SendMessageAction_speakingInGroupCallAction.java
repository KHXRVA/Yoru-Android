// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_SendMessageAction_speakingInGroupCallAction extends TLGen_SendMessageAction {
    public static final int constructor = 0xd92c2285;

    @Override
    public String getName() {
        return "speakingInGroupCallAction";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
