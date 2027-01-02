// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;

public class TLGen_BotInlineMessage_botInlineMessageMediaGeo extends TLGen_BotInlineMessage {
    public static final int constructor = 0x51846fd;

    int flags;

    @Override
    public String getName() {
        return "botInlineMessageMediaGeo";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        geo = TLGen_GeoPoint.TLdeserialize(stream, stream.readInt32(exception), exception);
        if (hasFlag(flags, FLAG_0)) {
            heading = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_1)) {
            period = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_3)) {
            proximity_notification_radius = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_2)) {
            reply_markup = TLRPC.ReplyMarkup.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        geo.serializeToStream(stream);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt32(heading);
        }
        if (hasFlag(flags, FLAG_1)) {
            stream.writeInt32(period);
        }
        if (hasFlag(flags, FLAG_3)) {
            stream.writeInt32(proximity_notification_radius);
        }
        if (hasFlag(flags, FLAG_2)) {
            reply_markup.serializeToStream(stream);
        }
    }
}
