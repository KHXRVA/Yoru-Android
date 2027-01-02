// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_PostInteractionCounters_postInteractionCountersMessage extends TLGen_PostInteractionCounters {
    public static final int constructor = 0xe7058e7f;

    public int msg_id;
    public int views;
    public int forwards;
    public int reactions;

    @Override
    public String getName() {
        return "postInteractionCountersMessage";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        msg_id = stream.readInt32(exception);
        views = stream.readInt32(exception);
        forwards = stream.readInt32(exception);
        reactions = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(msg_id);
        stream.writeInt32(views);
        stream.writeInt32(forwards);
        stream.writeInt32(reactions);
    }
}
