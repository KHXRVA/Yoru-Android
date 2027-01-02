// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_messages_DhConfig_dhConfig extends TLGen_messages_DhConfig {
    public static final int constructor = 0x2c221edd;

    @Override
    public String getName() {
        return "messages.dhConfig";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        g = stream.readInt32(exception);
        p = stream.readByteArray(exception);
        version = stream.readInt32(exception);
        random = stream.readByteArray(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(g);
        stream.writeByteArray(p);
        stream.writeInt32(version);
        stream.writeByteArray(random);
    }
}
