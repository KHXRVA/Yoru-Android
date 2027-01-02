// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_MessageAction_messageActionChannelCreate extends TLGen_MessageAction {
    public static final int constructor = 0x95d2ac92;

    @Override
    public String getName() {
        return "messageActionChannelCreate";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        title = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(title);
    }
}
