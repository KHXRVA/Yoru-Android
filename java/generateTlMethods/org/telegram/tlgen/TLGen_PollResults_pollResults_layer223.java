// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

final class TLGen_PollResults_pollResults_layer223 extends TLGen_PollResults_pollResults {
    public static final int constructor = 0x7adf2420;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        flags &= ~(FLAG_5 | FLAG_6 | FLAG_7);
        min = hasFlag(flags, FLAG_0);
        if (hasFlag(flags, FLAG_1)) {
            results = Vector.deserialize(stream, TLGen_PollAnswerVoters::TLdeserialize, exception);
        }
        if (hasFlag(flags, FLAG_2)) {
            total_voters = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_3)) {
            recent_voters = Vector.deserialize(stream, TLGen_Peer::TLdeserialize, exception);
        }
        if (hasFlag(flags, FLAG_4)) {
            solution = stream.readString(exception);
            solution_entities = Vector.deserialize(stream, TLRPC.MessageEntity::TLdeserialize, exception);
        }
    }
}
