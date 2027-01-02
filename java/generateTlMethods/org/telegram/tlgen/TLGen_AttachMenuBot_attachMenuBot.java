// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

public class TLGen_AttachMenuBot_attachMenuBot extends TLGen_AttachMenuBot {
    public static final int constructor = 0xd90d8dfe;

    @Override
    public String getName() {
        return "attachMenuBot";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        inactive = hasFlag(flags, FLAG_0);
        has_settings = hasFlag(flags, FLAG_1);
        request_write_access = hasFlag(flags, FLAG_2);
        show_in_attach_menu = hasFlag(flags, FLAG_3);
        show_in_side_menu = hasFlag(flags, FLAG_4);
        side_menu_disclaimer_needed = hasFlag(flags, FLAG_5);
        bot_id = stream.readInt64(exception);
        short_name = stream.readString(exception);
        if (hasFlag(flags, FLAG_3)) {
            peer_types = Vector.deserializeEnum(stream, TLGen_AttachMenuPeerType::TLdeserialize, exception);
        }
        icons = Vector.deserialize(stream, TLGen_AttachMenuBotIcon::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, inactive);
        flags = setFlag(flags, FLAG_1, has_settings);
        flags = setFlag(flags, FLAG_2, request_write_access);
        flags = setFlag(flags, FLAG_3, show_in_attach_menu);
        flags = setFlag(flags, FLAG_4, show_in_side_menu);
        flags = setFlag(flags, FLAG_5, side_menu_disclaimer_needed);
        stream.writeInt32(flags);
        stream.writeInt64(bot_id);
        stream.writeString(short_name);
        if (hasFlag(flags, FLAG_3)) {
            Vector.serializeEnum(stream, peer_types);
        }
        Vector.serialize(stream, icons);
    }
}
