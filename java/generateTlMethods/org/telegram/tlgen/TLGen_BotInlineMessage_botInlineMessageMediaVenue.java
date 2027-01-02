// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;

public class TLGen_BotInlineMessage_botInlineMessageMediaVenue extends TLGen_BotInlineMessage {
    public static final int constructor = 0x8a86659c;

    public int flags;

    @Override
    public String getName() {
        return "botInlineMessageMediaVenue";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        geo = TLGen_GeoPoint.TLdeserialize(stream, stream.readInt32(exception), exception);
        title = stream.readString(exception);
        address = stream.readString(exception);
        provider = stream.readString(exception);
        venue_id = stream.readString(exception);
        venue_type = stream.readString(exception);
        if (hasFlag(flags, FLAG_2)) {
            reply_markup = TLRPC.ReplyMarkup.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        geo.serializeToStream(stream);
        stream.writeString(title);
        stream.writeString(address);
        stream.writeString(provider);
        stream.writeString(venue_id);
        stream.writeString(venue_type);
        if (hasFlag(flags, FLAG_2)) {
            reply_markup.serializeToStream(stream);
        }
    }
}
