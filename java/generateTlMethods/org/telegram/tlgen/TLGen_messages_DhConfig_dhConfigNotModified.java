// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_messages_DhConfig_dhConfigNotModified extends TLGen_messages_DhConfig {
    public static final int constructor = 0xc0e24635;

    @Override
    public String getName() {
        return "messages.dhConfigNotModified";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        random = stream.readByteArray(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeByteArray(random);
    }
}
