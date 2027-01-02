// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_InputCollectible_inputCollectibleUsername extends TLGen_InputCollectible {
    public static final int constructor = 0xe39460a9;

    public String username;

    @Override
    public String getName() {
        return "inputCollectibleUsername";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        username = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(username);
    }
}
