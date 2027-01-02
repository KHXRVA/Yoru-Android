// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

public class TLGen_MessageReactions_messageReactions extends TLGen_MessageReactions {
    public static final int constructor = 0xa339f0b;

    @Override
    public String getName() {
        return "messageReactions";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        min = hasFlag(flags, FLAG_0);
        can_see_list = hasFlag(flags, FLAG_2);
        reactions_as_tags = hasFlag(flags, FLAG_3);
        results = Vector.deserialize(stream, TLRPC.ReactionCount::TLdeserialize, exception);
        if (hasFlag(flags, FLAG_1)) {
            recent_reactions = Vector.deserialize(stream, TLGen_MessagePeerReaction::TLdeserialize, exception);
        }
        if (hasFlag(flags, FLAG_4)) {
            top_reactors = Vector.deserialize(stream, TLGen_MessageReactor::TLdeserialize, exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, min);
        flags = setFlag(flags, FLAG_2, can_see_list);
        flags = setFlag(flags, FLAG_3, reactions_as_tags);
        stream.writeInt32(flags);
        Vector.serialize(stream, results);
        if (hasFlag(flags, FLAG_1)) {
            Vector.serialize(stream, recent_reactions);
        }
        if (hasFlag(flags, FLAG_4)) {
            Vector.serialize(stream, top_reactors);
        }
    }
}
