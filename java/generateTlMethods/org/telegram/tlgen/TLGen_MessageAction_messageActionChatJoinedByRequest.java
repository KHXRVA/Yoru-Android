// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_MessageAction_messageActionChatJoinedByRequest extends TLGen_MessageAction {
    public static final int constructor = 0xebbca3cb;

    @Override
    public String getName() {
        return "messageActionChatJoinedByRequest";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
