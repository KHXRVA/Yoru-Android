// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public class TLMethod_messages_editMessage extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0x56a3cbbd;

    public int flags;
    public boolean no_webpage;
    public boolean invert_media;
    public boolean transcribed;
    public TLGen_InputPeer peer;
    public int id;
    public String message;
    public ArrayList<TLGen_TranscriptionTimestamp> transcription_timestamps;
    public TLRPC.InputMedia media;
    public TLRPC.ReplyMarkup reply_markup;
    public ArrayList<TLRPC.MessageEntity> entities = new ArrayList<>();
    public int schedule_date;
    public int schedule_repeat_period;
    public int quick_reply_shortcut_id;
    public TLGen_InputRichMessage rich_message;

    @Override
    public String getName() {
        return "messages.editMessage";
    }

    @Override
    public TLGen_Updates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Updates.TLdeserialize(stream, constructor, exception);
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
        flags = setFlag(flags, FLAG_23, rich_message != null);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
        stream.writeInt32(id);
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
        if (hasFlag(flags, FLAG_15)) {
            stream.writeInt32(schedule_date);
        }
        if (hasFlag(flags, FLAG_18)) {
            stream.writeInt32(schedule_repeat_period);
        }
        if (hasFlag(flags, FLAG_17)) {
            stream.writeInt32(quick_reply_shortcut_id);
        }
        if (hasFlag(flags, FLAG_23)) {
            rich_message.serializeToStream(stream);
        }
    }
}
