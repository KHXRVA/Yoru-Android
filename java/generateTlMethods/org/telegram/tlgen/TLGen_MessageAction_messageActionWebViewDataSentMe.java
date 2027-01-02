// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_MessageAction_messageActionWebViewDataSentMe extends TLGen_MessageAction {
    public static final int constructor = 0x47dd8079;

    public String text;
    public String data;

    @Override
    public String getName() {
        return "messageActionWebViewDataSentMe";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        text = stream.readString(exception);
        data = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(text);
        stream.writeString(data);
    }
}
