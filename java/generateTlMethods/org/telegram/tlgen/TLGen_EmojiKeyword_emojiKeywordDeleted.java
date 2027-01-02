// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_EmojiKeyword_emojiKeywordDeleted extends TLGen_EmojiKeyword {
    public static final int constructor = 0x236df622;

    public String keyword;
    public ArrayList<String> emoticons = new ArrayList<>();

    @Override
    public String getName() {
        return "emojiKeywordDeleted";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        keyword = stream.readString(exception);
        emoticons = Vector.deserializeString(stream, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(keyword);
        Vector.serializeString(stream, emoticons);
    }
}
