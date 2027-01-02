// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_ChatReactions_chatReactionsAll extends TLGen_ChatReactions {
    public static final int constructor = 0x52928bca;

    private int flags;
    public boolean allow_custom;

    @Override
    public String getName() {
        return "chatReactionsAll";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        allow_custom = hasFlag(flags, FLAG_0);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, allow_custom);
        stream.writeInt32(flags);
    }
}
