// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_GroupCallParticipantVideoSourceGroup extends TLObject {
    public static final int constructor = 0xdcb118b7;

    public String semantics;
    public ArrayList<Integer> sources = new ArrayList<>();

    public static TLGen_GroupCallParticipantVideoSourceGroup TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_GroupCallParticipantVideoSourceGroup result = TLGen_GroupCallParticipantVideoSourceGroup.constructor != constructor ? null : new TLGen_GroupCallParticipantVideoSourceGroup();
        return TLdeserialize("groupCallParticipantVideoSourceGroup", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "groupCallParticipantVideoSourceGroup";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        semantics = stream.readString(exception);
        sources = Vector.deserializeInt(stream, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(semantics);
        Vector.serializeInt(stream, sources);
    }
}
