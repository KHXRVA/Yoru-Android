// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updateEmojiGameInfo extends TLGen_Update {
    public static final int constructor = 0xfb9c547a;

    public TLGen_messages_EmojiGameInfo info;

    @Override
    public String getName() {
        return "updateEmojiGameInfo";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        info = TLGen_messages_EmojiGameInfo.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        info.serializeToStream(stream);
    }
}
