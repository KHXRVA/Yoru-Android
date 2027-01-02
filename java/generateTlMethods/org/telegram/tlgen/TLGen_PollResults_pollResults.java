// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

public class TLGen_PollResults_pollResults extends TLGen_PollResults {
    public static final int constructor = 0xba7bb15e;

    @Override
    public String getName() {
        return "pollResults";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        min = hasFlag(flags, FLAG_0);
        has_unread_votes = hasFlag(flags, FLAG_6);
        can_view_stats = hasFlag(flags, FLAG_7);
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
        if (hasFlag(flags, FLAG_5)) {
            solution_media = TLRPC.MessageMedia.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, min);
        flags = setFlag(flags, FLAG_6, has_unread_votes);
        flags = setFlag(flags, FLAG_7, can_view_stats);
        flags = setFlag(flags, FLAG_5, solution_media != null);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_1)) {
            Vector.serialize(stream, results);
        }
        if (hasFlag(flags, FLAG_2)) {
            stream.writeInt32(total_voters);
        }
        if (hasFlag(flags, FLAG_3)) {
            Vector.serialize(stream, recent_voters);
        }
        if (hasFlag(flags, FLAG_4)) {
            stream.writeString(solution);
            Vector.serialize(stream, solution_entities);
        }
        if (hasFlag(flags, FLAG_5)) {
            solution_media.serializeToStream(stream);
        }
    }
}
