// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_messages_AvailableEffects_availableEffectsNotModified extends TLGen_messages_AvailableEffects {
    public static final int constructor = 0xd1ed9a5b;

    @Override
    public String getName() {
        return "messages.availableEffectsNotModified";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
