// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_BotInlineResult_botInlineResult extends TLGen_BotInlineResult {
    public static final int constructor = 0x11965f3a;

    private int flags;

    @Override
    public String getName() {
        return "botInlineResult";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        id = stream.readString(exception);
        type = stream.readString(exception);
        if (hasFlag(flags, FLAG_1)) {
            title = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_2)) {
            description = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_3)) {
            url = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_4)) {
            thumb = TLGen_WebDocument.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_5)) {
            content = TLGen_WebDocument.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        send_message = TLGen_BotInlineMessage.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        stream.writeString(id);
        stream.writeString(type);
        if (hasFlag(flags, FLAG_1)) {
            stream.writeString(title);
        }
        if (hasFlag(flags, FLAG_2)) {
            stream.writeString(description);
        }
        if (hasFlag(flags, FLAG_3)) {
            stream.writeString(url);
        }
        if (hasFlag(flags, FLAG_4)) {
            thumb.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_5)) {
            content.serializeToStream(stream);
        }
        send_message.serializeToStream(stream);
    }
}
