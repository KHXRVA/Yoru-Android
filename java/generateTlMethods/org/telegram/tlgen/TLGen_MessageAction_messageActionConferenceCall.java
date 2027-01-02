// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_MessageAction_messageActionConferenceCall extends TLGen_MessageAction {
    public static final int constructor = 0x2ffe2f7a;

    public boolean missed;
    public boolean active;
    public long call_id;
    public ArrayList<TLGen_Peer> other_participants = new ArrayList<>();

    @Override
    public String getName() {
        return "messageActionConferenceCall";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        missed = hasFlag(flags, FLAG_0);
        active = hasFlag(flags, FLAG_1);
        video = hasFlag(flags, FLAG_4);
        call_id = stream.readInt64(exception);
        if (hasFlag(flags, FLAG_2)) {
            duration = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_3)) {
            other_participants = Vector.deserialize(stream, TLGen_Peer::TLdeserialize, exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, missed);
        flags = setFlag(flags, FLAG_1, active);
        flags = setFlag(flags, FLAG_4, video);
        stream.writeInt32(flags);
        stream.writeInt64(call_id);
        if (hasFlag(flags, FLAG_2)) {
            stream.writeInt32(duration);
        }
        if (hasFlag(flags, FLAG_3)) {
            Vector.serialize(stream, other_participants);
        }
    }
}
