// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

public final class TLGen_EmojiGroup_emojiGroupGreeting extends TLGen_EmojiGroup {
    public static final int constructor = 0x80d26cc7;

    @Override
    public String getName() {
        return "emojiGroupGreeting";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        title = stream.readString(exception);
        icon_emoji_id = stream.readInt64(exception);
        emoticons = Vector.deserializeString(stream, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(title);
        stream.writeInt64(icon_emoji_id);
        Vector.serializeString(stream, emoticons);
    }
}
