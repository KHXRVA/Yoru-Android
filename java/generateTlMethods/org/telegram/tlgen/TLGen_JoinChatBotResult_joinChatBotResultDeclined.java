// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_JoinChatBotResult_joinChatBotResultDeclined extends TLGen_JoinChatBotResult {
    public static final int constructor = 0xefa0194;

    @Override
    public String getName() {
        return "joinChatBotResultDeclined";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
