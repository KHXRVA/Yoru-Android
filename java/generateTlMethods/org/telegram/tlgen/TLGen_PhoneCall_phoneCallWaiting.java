// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_PhoneCall_phoneCallWaiting extends TLGen_PhoneCall {
    public static final int constructor = 0xc5226f17;

    private int flags;

    @Override
    public String getName() {
        return "phoneCallWaiting";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        video = hasFlag(flags, FLAG_6);
        id = stream.readInt64(exception);
        access_hash = stream.readInt64(exception);
        date = stream.readInt32(exception);
        admin_id = stream.readInt64(exception);
        participant_id = stream.readInt64(exception);
        protocol = TLGen_PhoneCallProtocol.TLdeserialize(stream, stream.readInt32(exception), exception);
        if (hasFlag(flags, FLAG_0)) {
            receive_date = stream.readInt32(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_6, video);
        stream.writeInt32(flags);
        stream.writeInt64(id);
        stream.writeInt64(access_hash);
        stream.writeInt32(date);
        stream.writeInt64(admin_id);
        stream.writeInt64(participant_id);
        protocol.serializeToStream(stream);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt32(receive_date);
        }
    }
}
