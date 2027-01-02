// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLRPC;

final class TLGen_BotInlineMessage_botInlineMessageMediaGeo_layer119 extends TLGen_BotInlineMessage_botInlineMessageMediaGeo {
    public static final int constructor = 0xb722de65;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        flags &= ~(FLAG_0 | FLAG_3);
        flags |= FLAG_1;
        geo = TLGen_GeoPoint.TLdeserialize(stream, stream.readInt32(exception), exception);
        period = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_2)) {
            reply_markup = TLRPC.ReplyMarkup.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
    }
}
