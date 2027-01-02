// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_messages_Reactions_reactions extends TLGen_messages_Reactions {
    public static final int constructor = 0xeafdf716;

    public long hash;
    public ArrayList<TLRPC.Reaction> reactions = new ArrayList<>();

    @Override
    public String getName() {
        return "messages.reactions";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        hash = stream.readInt64(exception);
        reactions = Vector.deserialize(stream, TLRPC.Reaction::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(hash);
        Vector.serialize(stream, reactions);
    }
}
