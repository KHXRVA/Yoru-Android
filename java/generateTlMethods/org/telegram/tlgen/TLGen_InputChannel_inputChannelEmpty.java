// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_InputChannel_inputChannelEmpty extends TLGen_InputChannel {
    public static final int constructor = 0xee8c1e86;

    @Override
    public String getName() {
        return "inputChannelEmpty";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
