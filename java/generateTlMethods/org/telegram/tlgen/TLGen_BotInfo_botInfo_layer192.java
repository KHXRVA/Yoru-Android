// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

final class TLGen_BotInfo_botInfo_layer192 extends TLGen_BotInfo_botInfo {
    public static final int constructor = 0x82437e74;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        flags &= ~(FLAG_8 | FLAG_9);
        has_preview_medias = hasFlag(flags, FLAG_6);
        if (hasFlag(flags, FLAG_0)) {
            user_id = stream.readInt64(exception);
        }
        if (hasFlag(flags, FLAG_1)) {
            description = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_4)) {
            description_photo = TLRPC.Photo.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_5)) {
            description_document = TLRPC.Document.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_2)) {
            commands = Vector.deserialize(stream, TLGen_BotCommand::TLdeserialize, exception);
        }
        if (hasFlag(flags, FLAG_3)) {
            menu_button = TLGen_BotMenuButton.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_7)) {
            privacy_policy_url = stream.readString(exception);
        }
    }
}
