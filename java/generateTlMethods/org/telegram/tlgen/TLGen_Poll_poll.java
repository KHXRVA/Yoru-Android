// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

public class TLGen_Poll_poll extends TLGen_Poll {
    public static final int constructor = 0x966e2dbf;

    @Override
    public String getName() {
        return "poll";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        id = stream.readInt64(exception);
        flags = stream.readInt32(exception);
        closed = hasFlag(flags, FLAG_0);
        public_voters = hasFlag(flags, FLAG_1);
        multiple_choice = hasFlag(flags, FLAG_2);
        quiz = hasFlag(flags, FLAG_3);
        open_answers = hasFlag(flags, FLAG_6);
        revoting_disabled = hasFlag(flags, FLAG_7);
        shuffle_answers = hasFlag(flags, FLAG_8);
        hide_results_until_close = hasFlag(flags, FLAG_9);
        creator = hasFlag(flags, FLAG_10);
        subscribers_only = hasFlag(flags, FLAG_11);
        question = TLRPC.TL_textWithEntities.TLdeserialize(stream, stream.readInt32(exception), exception);
        answers = Vector.deserialize(stream, TLRPC.PollAnswer::TLdeserialize, exception);
        if (hasFlag(flags, FLAG_4)) {
            close_period = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_5)) {
            close_date = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_12)) {
            countries_iso2 = Vector.deserializeString(stream, exception);
        }
        hash = stream.readInt64(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(id);
        flags = setFlag(flags, FLAG_0, closed);
        flags = setFlag(flags, FLAG_1, public_voters);
        flags = setFlag(flags, FLAG_2, multiple_choice);
        flags = setFlag(flags, FLAG_3, quiz);
        flags = setFlag(flags, FLAG_6, open_answers);
        flags = setFlag(flags, FLAG_7, revoting_disabled);
        flags = setFlag(flags, FLAG_8, shuffle_answers);
        flags = setFlag(flags, FLAG_9, hide_results_until_close);
        flags = setFlag(flags, FLAG_10, creator);
        flags = setFlag(flags, FLAG_11, subscribers_only);
        stream.writeInt32(flags);
        question.serializeToStream(stream);
        Vector.serialize(stream, answers);
        if (hasFlag(flags, FLAG_4)) {
            stream.writeInt32(close_period);
        }
        if (hasFlag(flags, FLAG_5)) {
            stream.writeInt32(close_date);
        }
        if (hasFlag(flags, FLAG_12)) {
            Vector.serializeString(stream, countries_iso2);
        }
        stream.writeInt64(hash);
    }
}
