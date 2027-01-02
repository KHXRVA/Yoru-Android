// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public class TLGen_MessageAction_messageActionSetChatTheme extends TLGen_MessageAction {
    public static final int constructor = 0xb91bbd3a;

    public TLGen_ChatTheme theme;

    @Override
    public String getName() {
        return "messageActionSetChatTheme";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        theme = TLGen_ChatTheme.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        theme.serializeToStream(stream);
    }
}
