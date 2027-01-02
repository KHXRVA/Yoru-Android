// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_phone_GroupCall extends TLObject {
    public static final int constructor = 0x9e727aad;

    public TLGen_GroupCall call;
    public ArrayList<TLGen_GroupCallParticipant> participants = new ArrayList<>();
    public String participants_next_offset;
    public ArrayList<TLGen_Chat> chats = new ArrayList<>();
    public ArrayList<TLGen_User> users = new ArrayList<>();

    public static TLGen_phone_GroupCall TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_phone_GroupCall result = TLGen_phone_GroupCall.constructor != constructor ? null : new TLGen_phone_GroupCall();
        return TLdeserialize("phone.groupCall", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "phone.groupCall";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        call = TLGen_GroupCall.TLdeserialize(stream, stream.readInt32(exception), exception);
        participants = Vector.deserialize(stream, TLGen_GroupCallParticipant::TLdeserialize, exception);
        participants_next_offset = stream.readString(exception);
        chats = Vector.deserialize(stream, TLGen_Chat::TLdeserialize, exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        call.serializeToStream(stream);
        Vector.serialize(stream, participants);
        stream.writeString(participants_next_offset);
        Vector.serialize(stream, chats);
        Vector.serialize(stream, users);
    }
}
