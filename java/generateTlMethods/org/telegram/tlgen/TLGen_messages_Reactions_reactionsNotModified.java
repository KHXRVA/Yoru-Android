// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_messages_Reactions_reactionsNotModified extends TLGen_messages_Reactions {
    public static final int constructor = 0xb06fdbdf;

    @Override
    public String getName() {
        return "messages.reactionsNotModified";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
