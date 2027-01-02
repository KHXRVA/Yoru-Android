// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_MessageAction_messageActionTopicCreate extends TLGen_MessageAction {
    public static final int constructor = 0xd999256;

    public boolean title_missing;
    public int icon_color;
    public long icon_emoji_id;

    @Override
    public String getName() {
        return "messageActionTopicCreate";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        title_missing = hasFlag(flags, FLAG_1);
        title = stream.readString(exception);
        icon_color = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_0)) {
            icon_emoji_id = stream.readInt64(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_1, title_missing);
        stream.writeInt32(flags);
        stream.writeString(title);
        stream.writeInt32(icon_color);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt64(icon_emoji_id);
        }
    }
}
