// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_phone_getGroupParticipants extends TLMethod<TLGen_phone_GroupParticipants> {
    public static final int constructor = 0xc558d8ab;

    public TLGen_InputGroupCall call;
    public ArrayList<TLGen_InputPeer> ids = new ArrayList<>();
    public ArrayList<Integer> sources = new ArrayList<>();
    public String offset;
    public int limit;

    @Override
    public String getName() {
        return "phone.getGroupParticipants";
    }

    @Override
    public TLGen_phone_GroupParticipants deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_phone_GroupParticipants.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        call.serializeToStream(stream);
        Vector.serialize(stream, ids);
        Vector.serializeInt(stream, sources);
        stream.writeString(offset);
        stream.writeInt32(limit);
    }
}
