// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_PhoneConnection_phoneConnection extends TLGen_PhoneConnection {
    public static final int constructor = 0x9cc123c7;

    private int flags;

    @Override
    public String getName() {
        return "phoneConnection";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        tcp = hasFlag(flags, FLAG_0);
        id = stream.readInt64(exception);
        ip = stream.readString(exception);
        ipv6 = stream.readString(exception);
        port = stream.readInt32(exception);
        peer_tag = stream.readByteArray(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, tcp);
        stream.writeInt32(flags);
        stream.writeInt64(id);
        stream.writeString(ip);
        stream.writeString(ipv6);
        stream.writeInt32(port);
        stream.writeByteArray(peer_tag);
    }
}
