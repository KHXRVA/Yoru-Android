// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

public class TLGen_BotInlineResult_botInlineMediaResult extends TLGen_BotInlineResult {
    public static final int constructor = 0x92c86cf3;

    int flags;

    @Override
    public String getName() {
        return "botInlineMediaResult";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        transcribed = hasFlag(flags, FLAG_4);
        id = stream.readString(exception);
        type = stream.readString(exception);
        if (hasFlag(flags, FLAG_0)) {
            photo = TLRPC.Photo.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_1)) {
            document = TLRPC.Document.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_2)) {
            title = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_3)) {
            description = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_5)) {
            transcription_timestamps = Vector.deserialize(stream, TLGen_TranscriptionTimestamp::TLdeserialize, exception);
        }
        send_message = TLGen_BotInlineMessage.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_4, transcribed);
        flags = setFlag(flags, FLAG_5, transcription_timestamps != null);
        stream.writeInt32(flags);
        stream.writeString(id);
        stream.writeString(type);
        if (hasFlag(flags, FLAG_0)) {
            photo.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_1)) {
            document.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_2)) {
            stream.writeString(title);
        }
        if (hasFlag(flags, FLAG_3)) {
            stream.writeString(description);
        }
        if (hasFlag(flags, FLAG_5)) {
            Vector.serialize(stream, transcription_timestamps);
        }
        send_message.serializeToStream(stream);
    }
}
