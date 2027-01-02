// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_SendMessageAction_sendMessageEmojiInteraction extends TLGen_SendMessageAction {
    public static final int constructor = 0x25972bcb;

    public String emoticon;
    public int msg_id;
    public TLGen_DataJSON interaction;

    @Override
    public String getName() {
        return "sendMessageEmojiInteraction";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        emoticon = stream.readString(exception);
        msg_id = stream.readInt32(exception);
        interaction = TLGen_DataJSON.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(emoticon);
        stream.writeInt32(msg_id);
        interaction.serializeToStream(stream);
    }
}
