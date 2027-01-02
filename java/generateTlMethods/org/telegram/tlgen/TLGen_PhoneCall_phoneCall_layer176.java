// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.Vector;

final class TLGen_PhoneCall_phoneCall_layer176 extends TLGen_PhoneCall_phoneCall {
    public static final int constructor = 0x967f7c67;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        flags &= ~(FLAG_7 | FLAG_8);
        p2p_allowed = hasFlag(flags, FLAG_5);
        video = hasFlag(flags, FLAG_6);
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
    }
}
