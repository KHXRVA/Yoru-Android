// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_Update_updateGroupCallParticipants extends TLGen_Update {
    public static final int constructor = 0xf2ebdb4e;

    public TLGen_InputGroupCall call;
    public ArrayList<TLGen_GroupCallParticipant> participants = new ArrayList<>();
    public int version;

    @Override
    public String getName() {
        return "updateGroupCallParticipants";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        call = TLGen_InputGroupCall.TLdeserialize(stream, stream.readInt32(exception), exception);
        participants = Vector.deserialize(stream, TLGen_GroupCallParticipant::TLdeserialize, exception);
        version = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        call.serializeToStream(stream);
        Vector.serialize(stream, participants);
        stream.writeInt32(version);
    }
}
