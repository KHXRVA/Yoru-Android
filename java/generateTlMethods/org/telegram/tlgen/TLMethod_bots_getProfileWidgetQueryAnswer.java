// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_bots_getProfileWidgetQueryAnswer extends TLMethod<TLGen_messages_BotWidgetQueryAnswer> {
    public static final int constructor = 0x85748074;

    public TLGen_InputUser bot;
    public TLGen_WidgetQueryType query_type;
    public byte[] data;

    @Override
    public String getName() {
        return "bots.getProfileWidgetQueryAnswer";
    }

    @Override
    public TLGen_messages_BotWidgetQueryAnswer deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_BotWidgetQueryAnswer.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        bot.serializeToStream(stream);
        query_type.serializeToStream(stream);
        stream.writeByteArray(data);
    }
}
