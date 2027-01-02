// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_messages_editInlineBotMessage extends TLMethod<TLEnumObject<TLGen_Bool>> {
    public static final int constructor = 0x33908b3e;

    private int flags;
    public boolean no_webpage;
    public boolean invert_media;
    public boolean transcribed;
    public TLGen_InputBotInlineMessageID id;
    public String message;
    public ArrayList<TLGen_TranscriptionTimestamp> transcription_timestamps;
    public TLRPC.InputMedia media;
    public TLRPC.ReplyMarkup reply_markup;
    public ArrayList<TLRPC.MessageEntity> entities;
    public TLGen_InputRichMessage rich_message;

    @Override
    public String getName() {
        return "messages.editInlineBotMessage";
    }

    @Override
    public TLEnumObject<TLGen_Bool> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLEnumObject.TLdeserialize(stream, constructor, exception, TLGen_Bool::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_1, no_webpage);
        flags = setFlag(flags, FLAG_16, invert_media);
        flags = setFlag(flags, FLAG_24, transcribed);
        flags = setFlag(flags, FLAG_11, message != null);
        flags = setFlag(flags, FLAG_25, transcription_timestamps != null);
        flags = setFlag(flags, FLAG_14, media != null);
        flags = setFlag(flags, FLAG_2, reply_markup != null);
        flags = setFlag(flags, FLAG_3, entities != null);
        flags = setFlag(flags, FLAG_23, rich_message != null);
        stream.writeInt32(flags);
        id.serializeToStream(stream);
        if (hasFlag(flags, FLAG_11)) {
            stream.writeString(message);
        }
        if (hasFlag(flags, FLAG_25)) {
            Vector.serialize(stream, transcription_timestamps);
        }
        if (hasFlag(flags, FLAG_14)) {
            media.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_2)) {
            reply_markup.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_3)) {
            Vector.serialize(stream, entities);
        }
        if (hasFlag(flags, FLAG_23)) {
            rich_message.serializeToStream(stream);
        }
    }
}
