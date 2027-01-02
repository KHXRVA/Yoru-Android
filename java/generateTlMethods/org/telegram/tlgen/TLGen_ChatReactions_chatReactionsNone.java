// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_ChatReactions_chatReactionsNone extends TLGen_ChatReactions {
    public static final int constructor = 0xeafc32bc;

    @Override
    public String getName() {
        return "chatReactionsNone";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
