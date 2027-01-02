// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_phone_GroupParticipants extends TLObject {
    public static final int constructor = 0xf47751b6;

    public int count;
    public ArrayList<TLGen_GroupCallParticipant> participants = new ArrayList<>();
    public String next_offset;
    public ArrayList<TLGen_Chat> chats = new ArrayList<>();
    public ArrayList<TLGen_User> users = new ArrayList<>();
    public int version;

    public static TLGen_phone_GroupParticipants TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_phone_GroupParticipants result = TLGen_phone_GroupParticipants.constructor != constructor ? null : new TLGen_phone_GroupParticipants();
        return TLdeserialize("phone.groupParticipants", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "phone.groupParticipants";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        count = stream.readInt32(exception);
        participants = Vector.deserialize(stream, TLGen_GroupCallParticipant::TLdeserialize, exception);
        next_offset = stream.readString(exception);
        chats = Vector.deserialize(stream, TLGen_Chat::TLdeserialize, exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
        version = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(count);
        Vector.serialize(stream, participants);
        stream.writeString(next_offset);
        Vector.serialize(stream, chats);
        Vector.serialize(stream, users);
        stream.writeInt32(version);
    }
}
