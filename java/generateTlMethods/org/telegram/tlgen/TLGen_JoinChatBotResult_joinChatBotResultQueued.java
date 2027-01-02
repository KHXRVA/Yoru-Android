// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_JoinChatBotResult_joinChatBotResultQueued extends TLGen_JoinChatBotResult {
    public static final int constructor = 0x98a3a840;

    @Override
    public String getName() {
        return "joinChatBotResultQueued";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
