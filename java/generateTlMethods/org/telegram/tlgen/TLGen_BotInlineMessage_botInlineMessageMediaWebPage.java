// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

public final class TLGen_BotInlineMessage_botInlineMessageMediaWebPage extends TLGen_BotInlineMessage {
    public static final int constructor = 0x809ad9a6;

    public int flags;
    public boolean force_large_media;
    public boolean force_small_media;
    public boolean manual;
    public boolean safe;
    public String url;

    @Override
    public String getName() {
        return "botInlineMessageMediaWebPage";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        invert_media = hasFlag(flags, FLAG_3);
        force_large_media = hasFlag(flags, FLAG_4);
        force_small_media = hasFlag(flags, FLAG_5);
        manual = hasFlag(flags, FLAG_7);
        safe = hasFlag(flags, FLAG_8);
        message = stream.readString(exception);
        if (hasFlag(flags, FLAG_1)) {
            entities = Vector.deserialize(stream, TLRPC.MessageEntity::TLdeserialize, exception);
        }
        url = stream.readString(exception);
        if (hasFlag(flags, FLAG_2)) {
            reply_markup = TLRPC.ReplyMarkup.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_3, invert_media);
        flags = setFlag(flags, FLAG_4, force_large_media);
        flags = setFlag(flags, FLAG_5, force_small_media);
        flags = setFlag(flags, FLAG_7, manual);
        flags = setFlag(flags, FLAG_8, safe);
        stream.writeInt32(flags);
        stream.writeString(message);
        if (hasFlag(flags, FLAG_1)) {
            Vector.serialize(stream, entities);
        }
        stream.writeString(url);
        if (hasFlag(flags, FLAG_2)) {
            reply_markup.serializeToStream(stream);
        }
    }
}
