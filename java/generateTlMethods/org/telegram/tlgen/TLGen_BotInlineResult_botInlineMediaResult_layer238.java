// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLRPC;

final class TLGen_BotInlineResult_botInlineMediaResult_layer238 extends TLGen_BotInlineResult_botInlineMediaResult {
    public static final int constructor = 0x17db940b;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        flags &= ~(FLAG_4 | FLAG_5);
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
        send_message = TLGen_BotInlineMessage.TLdeserialize(stream, stream.readInt32(exception), exception);
    }
}
