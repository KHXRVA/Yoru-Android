// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_PhoneConnection_phoneConnectionWebrtc extends TLGen_PhoneConnection {
    public static final int constructor = 0x635fe375;

    private int flags;

    @Override
    public String getName() {
        return "phoneConnectionWebrtc";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        turn = hasFlag(flags, FLAG_0);
        stun = hasFlag(flags, FLAG_1);
        id = stream.readInt64(exception);
        ip = stream.readString(exception);
        ipv6 = stream.readString(exception);
        port = stream.readInt32(exception);
        username = stream.readString(exception);
        password = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, turn);
        flags = setFlag(flags, FLAG_1, stun);
        stream.writeInt32(flags);
        stream.writeInt64(id);
        stream.writeString(ip);
        stream.writeString(ipv6);
        stream.writeInt32(port);
        stream.writeString(username);
        stream.writeString(password);
    }
}
