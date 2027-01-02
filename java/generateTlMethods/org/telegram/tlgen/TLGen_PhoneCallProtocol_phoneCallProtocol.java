// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

public class TLGen_PhoneCallProtocol_phoneCallProtocol extends TLGen_PhoneCallProtocol {
    public static final int constructor = 0xfc878fc8;

    @Override
    public String getName() {
        return "phoneCallProtocol";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        udp_p2p = hasFlag(flags, FLAG_0);
        udp_reflector = hasFlag(flags, FLAG_1);
        min_layer = stream.readInt32(exception);
        max_layer = stream.readInt32(exception);
        library_versions = Vector.deserializeString(stream, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, udp_p2p);
        flags = setFlag(flags, FLAG_1, udp_reflector);
        stream.writeInt32(flags);
        stream.writeInt32(min_layer);
        stream.writeInt32(max_layer);
        Vector.serializeString(stream, library_versions);
    }
}
