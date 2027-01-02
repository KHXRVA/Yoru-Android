// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_ChatReactions_chatReactionsSome extends TLGen_ChatReactions {
    public static final int constructor = 0x661d4037;

    public ArrayList<TLRPC.Reaction> reactions = new ArrayList<>();

    @Override
    public String getName() {
        return "chatReactionsSome";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        reactions = Vector.deserialize(stream, TLRPC.Reaction::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        Vector.serialize(stream, reactions);
    }
}
