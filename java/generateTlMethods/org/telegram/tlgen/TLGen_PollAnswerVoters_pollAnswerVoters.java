// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

public class TLGen_PollAnswerVoters_pollAnswerVoters extends TLGen_PollAnswerVoters {
    public static final int constructor = 0x3645230a;

    @Override
    public String getName() {
        return "pollAnswerVoters";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        chosen = hasFlag(flags, FLAG_0);
        correct = hasFlag(flags, FLAG_1);
        option = stream.readByteArray(exception);
        if (hasFlag(flags, FLAG_2)) {
            voters = stream.readInt32(exception);
            recent_voters = Vector.deserialize(stream, TLGen_Peer::TLdeserialize, exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, chosen);
        flags = setFlag(flags, FLAG_1, correct);
        stream.writeInt32(flags);
        stream.writeByteArray(option);
        if (hasFlag(flags, FLAG_2)) {
            stream.writeInt32(voters);
            Vector.serialize(stream, recent_voters);
        }
    }
}
