// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

final class TLGen_Poll_poll_layer224 extends TLGen_Poll_poll {
    public static final int constructor = 0xb8425be9;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        id = stream.readInt64(exception);
        flags = stream.readInt32(exception);
        flags &= ~(FLAG_11 | FLAG_12);
        closed = hasFlag(flags, FLAG_0);
        public_voters = hasFlag(flags, FLAG_1);
        multiple_choice = hasFlag(flags, FLAG_2);
        quiz = hasFlag(flags, FLAG_3);
        open_answers = hasFlag(flags, FLAG_6);
        revoting_disabled = hasFlag(flags, FLAG_7);
        shuffle_answers = hasFlag(flags, FLAG_8);
        hide_results_until_close = hasFlag(flags, FLAG_9);
        creator = hasFlag(flags, FLAG_10);
        question = TLRPC.TL_textWithEntities.TLdeserialize(stream, stream.readInt32(exception), exception);
        answers = Vector.deserialize(stream, TLRPC.PollAnswer::TLdeserialize, exception);
        if (hasFlag(flags, FLAG_4)) {
            close_period = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_5)) {
            close_date = stream.readInt32(exception);
        }
        hash = stream.readInt64(exception);
    }
}
