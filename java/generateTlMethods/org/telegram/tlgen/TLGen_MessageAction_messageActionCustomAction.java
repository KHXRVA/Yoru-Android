// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_MessageAction_messageActionCustomAction extends TLGen_MessageAction {
    public static final int constructor = 0xfae69f56;

    public String message;

    @Override
    public String getName() {
        return "messageActionCustomAction";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        message = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(message);
    }
}
