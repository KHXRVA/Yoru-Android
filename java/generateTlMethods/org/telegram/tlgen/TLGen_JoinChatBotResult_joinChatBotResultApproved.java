// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_JoinChatBotResult_joinChatBotResultApproved extends TLGen_JoinChatBotResult {
    public static final int constructor = 0xae152a69;

    @Override
    public String getName() {
        return "joinChatBotResultApproved";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
