// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updateStoriesStealthMode extends TLGen_Update {
    public static final int constructor = 0x2c084dc1;

    public TLGen_StoriesStealthMode stealth_mode;

    @Override
    public String getName() {
        return "updateStoriesStealthMode";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        stealth_mode = TLGen_StoriesStealthMode.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stealth_mode.serializeToStream(stream);
    }
}
