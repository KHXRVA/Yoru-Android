// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.Vector;

final class TLGen_AttachMenuBot_attachMenuBot_layer142 extends TLGen_AttachMenuBot_attachMenuBot {
    public static final int constructor = 0xe93cb772;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        flags &= ~(FLAG_1 | FLAG_2 | FLAG_3 | FLAG_4 | FLAG_5);
        inactive = hasFlag(flags, FLAG_0);
        bot_id = stream.readInt64(exception);
        short_name = stream.readString(exception);
        icons = Vector.deserialize(stream, TLGen_AttachMenuBotIcon::TLdeserialize, exception);
    }
}
