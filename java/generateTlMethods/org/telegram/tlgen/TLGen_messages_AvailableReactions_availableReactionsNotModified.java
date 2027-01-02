// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_messages_AvailableReactions_availableReactionsNotModified extends TLGen_messages_AvailableReactions {
    public static final int constructor = 0x9f071957;

    @Override
    public String getName() {
        return "messages.availableReactionsNotModified";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
