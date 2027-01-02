// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_SendMessageAction_sendMessageEmojiInteractionSeen extends TLGen_SendMessageAction {
    public static final int constructor = 0xb665902e;

    public String emoticon;

    @Override
    public String getName() {
        return "sendMessageEmojiInteractionSeen";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        emoticon = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(emoticon);
    }
}
