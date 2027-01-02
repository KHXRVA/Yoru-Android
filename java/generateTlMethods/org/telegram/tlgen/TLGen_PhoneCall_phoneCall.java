// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

public class TLGen_PhoneCall_phoneCall extends TLGen_PhoneCall {
    public static final int constructor = 0x30535af5;

    int flags;
    public int start_date;

    @Override
    public String getName() {
        return "phoneCall";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        p2p_allowed = hasFlag(flags, FLAG_5);
        video = hasFlag(flags, FLAG_6);
        conference_supported = hasFlag(flags, FLAG_8);
        id = stream.readInt64(exception);
        access_hash = stream.readInt64(exception);
        date = stream.readInt32(exception);
        admin_id = stream.readInt64(exception);
        participant_id = stream.readInt64(exception);
        g_a_or_b = stream.readByteArray(exception);
        key_fingerprint = stream.readInt64(exception);
        protocol = TLGen_PhoneCallProtocol.TLdeserialize(stream, stream.readInt32(exception), exception);
        connections = Vector.deserialize(stream, TLGen_PhoneConnection::TLdeserialize, exception);
        start_date = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_7)) {
            custom_parameters = TLGen_DataJSON.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_5, p2p_allowed);
        flags = setFlag(flags, FLAG_6, video);
        flags = setFlag(flags, FLAG_8, conference_supported);
        stream.writeInt32(flags);
        stream.writeInt64(id);
        stream.writeInt64(access_hash);
        stream.writeInt32(date);
        stream.writeInt64(admin_id);
        stream.writeInt64(participant_id);
        stream.writeByteArray(g_a_or_b);
        stream.writeInt64(key_fingerprint);
        protocol.serializeToStream(stream);
        Vector.serialize(stream, connections);
        stream.writeInt32(start_date);
        if (hasFlag(flags, FLAG_7)) {
            custom_parameters.serializeToStream(stream);
        }
    }
}
