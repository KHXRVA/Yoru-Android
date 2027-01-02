// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

public final class TLGen_ephemeral_WelcomeMessages_welcomeMessages extends TLGen_ephemeral_WelcomeMessages {
    public static final int constructor = 0x104fc872;

    @Override
    public String getName() {
        return "ephemeral.welcomeMessages";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        hash = stream.readInt64(exception);
        messages = Vector.deserialize(stream, TLGen_EphemeralMessage::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(hash);
        Vector.serialize(stream, messages);
    }
}
