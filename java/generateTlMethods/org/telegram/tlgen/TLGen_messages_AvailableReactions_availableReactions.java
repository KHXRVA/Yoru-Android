// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_messages_AvailableReactions_availableReactions extends TLGen_messages_AvailableReactions {
    public static final int constructor = 0x768e3aad;

    public int hash;
    public ArrayList<TLGen_AvailableReaction> reactions = new ArrayList<>();

    @Override
    public String getName() {
        return "messages.availableReactions";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        hash = stream.readInt32(exception);
        reactions = Vector.deserialize(stream, TLGen_AvailableReaction::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(hash);
        Vector.serialize(stream, reactions);
    }
}
