// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_bots;

public class TLGen_BotInfo_botInfo extends TLGen_BotInfo {
    public static final int constructor = 0x4d8a0299;

    @Override
    public String getName() {
        return "botInfo";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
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
        if (hasFlag(flags, FLAG_8)) {
            app_settings = TL_bots.botAppSettings.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_9)) {
            verifier_settings = TL_bots.BotVerifierSettings.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_6, has_preview_medias);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt64(user_id);
        }
        if (hasFlag(flags, FLAG_1)) {
            stream.writeString(description);
        }
        if (hasFlag(flags, FLAG_4)) {
            description_photo.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_5)) {
            description_document.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_2)) {
            Vector.serialize(stream, commands);
        }
        if (hasFlag(flags, FLAG_3)) {
            menu_button.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_7)) {
            stream.writeString(privacy_policy_url);
        }
        if (hasFlag(flags, FLAG_8)) {
            app_settings.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_9)) {
            verifier_settings.serializeToStream(stream);
        }
    }
}
