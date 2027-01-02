// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_DcOption extends TLObject {
    public static final int constructor = 0x18b7a10d;

    private int flags;
    public boolean ipv6;
    public boolean media_only;
    public boolean tcpo_only;
    public boolean cdn;
    public boolean isStatic;
    public boolean this_port_only;
    public int id;
    public String ip_address;
    public int port;
    public byte[] secret;

    public static TLGen_DcOption TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_DcOption result = TLGen_DcOption.constructor != constructor ? null : new TLGen_DcOption();
        return TLdeserialize("dcOption", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "dcOption";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        ipv6 = hasFlag(flags, FLAG_0);
        media_only = hasFlag(flags, FLAG_1);
        tcpo_only = hasFlag(flags, FLAG_2);
        cdn = hasFlag(flags, FLAG_3);
        isStatic = hasFlag(flags, FLAG_4);
        this_port_only = hasFlag(flags, FLAG_5);
        id = stream.readInt32(exception);
        ip_address = stream.readString(exception);
        port = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_10)) {
            secret = stream.readByteArray(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, ipv6);
        flags = setFlag(flags, FLAG_1, media_only);
        flags = setFlag(flags, FLAG_2, tcpo_only);
        flags = setFlag(flags, FLAG_3, cdn);
        flags = setFlag(flags, FLAG_4, isStatic);
        flags = setFlag(flags, FLAG_5, this_port_only);
        stream.writeInt32(flags);
        stream.writeInt32(id);
        stream.writeString(ip_address);
        stream.writeInt32(port);
        if (hasFlag(flags, FLAG_10)) {
            stream.writeByteArray(secret);
        }
    }
}
