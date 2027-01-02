// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_getBotWidgetQueryAnswer extends TLMethod<TLGen_messages_BotWidgetQueryAnswer> {
    public static final int constructor = 0x5c550579;

    public TLGen_InputPeer peer;
    public int msg_id;
    public TLGen_WidgetQueryType query_type;
    public byte[] data;

    @Override
    public String getName() {
        return "messages.getBotWidgetQueryAnswer";
    }

    @Override
    public TLGen_messages_BotWidgetQueryAnswer deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_BotWidgetQueryAnswer.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
        stream.writeInt32(msg_id);
        query_type.serializeToStream(stream);
        stream.writeByteArray(data);
    }
}
