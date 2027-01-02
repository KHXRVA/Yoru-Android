// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_MessageAction_messageActionWebViewDataSent extends TLGen_MessageAction {
    public static final int constructor = 0xb4c38cb5;

    public String text;

    @Override
    public String getName() {
        return "messageActionWebViewDataSent";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        text = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(text);
    }
}
