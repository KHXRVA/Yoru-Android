// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_editInlineBotMessageWidgetData extends TLMethod<TLEnumObject<TLGen_Bool>> {
    public static final int constructor = 0x6396ce2b;

    private int flags;
    public TLGen_InputBotInlineMessageID id;
    public String public_data;
    public String chat_data;

    @Override
    public String getName() {
        return "messages.editInlineBotMessageWidgetData";
    }

    @Override
    public TLEnumObject<TLGen_Bool> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLEnumObject.TLdeserialize(stream, constructor, exception, TLGen_Bool::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, public_data != null);
        flags = setFlag(flags, FLAG_1, chat_data != null);
        stream.writeInt32(flags);
        id.serializeToStream(stream);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(public_data);
        }
        if (hasFlag(flags, FLAG_1)) {
            stream.writeString(chat_data);
        }
    }
}
