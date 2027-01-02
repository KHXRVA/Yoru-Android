// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

final class TLGen_MessageReactions_messageReactions_layer185 extends TLGen_MessageReactions_messageReactions {
    public static final int constructor = 0x4f2b9479;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        flags &= ~FLAG_4;
        min = hasFlag(flags, FLAG_0);
        can_see_list = hasFlag(flags, FLAG_2);
        reactions_as_tags = hasFlag(flags, FLAG_3);
        results = Vector.deserialize(stream, TLRPC.ReactionCount::TLdeserialize, exception);
        if (hasFlag(flags, FLAG_1)) {
            recent_reactions = Vector.deserialize(stream, TLGen_MessagePeerReaction::TLdeserialize, exception);
        }
    }
}
