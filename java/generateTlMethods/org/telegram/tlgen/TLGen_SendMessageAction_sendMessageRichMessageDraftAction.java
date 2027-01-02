// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_SendMessageAction_sendMessageRichMessageDraftAction extends TLGen_SendMessageAction {
    public static final int constructor = 0x52564893;

    private int flags;
    public boolean can_stop;
    public boolean keep_on_stop;
    public long random_id;
    public TLGen_RichMessage rich_message;

    @Override
    public String getName() {
        return "sendMessageRichMessageDraftAction";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        can_stop = hasFlag(flags, FLAG_0);
        keep_on_stop = hasFlag(flags, FLAG_1);
        random_id = stream.readInt64(exception);
        rich_message = TLGen_RichMessage.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, can_stop);
        flags = setFlag(flags, FLAG_1, keep_on_stop);
        stream.writeInt32(flags);
        stream.writeInt64(random_id);
        rich_message.serializeToStream(stream);
    }
}
