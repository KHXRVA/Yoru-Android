// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_EmojiKeywordsDifference extends TLObject {
    public static final int constructor = 0x5cc761bd;

    public String lang_code;
    public int from_version;
    public int version;
    public ArrayList<TLGen_EmojiKeyword> keywords = new ArrayList<>();

    public static TLGen_EmojiKeywordsDifference TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_EmojiKeywordsDifference result = TLGen_EmojiKeywordsDifference.constructor != constructor ? null : new TLGen_EmojiKeywordsDifference();
        return TLdeserialize("emojiKeywordsDifference", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "emojiKeywordsDifference";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        lang_code = stream.readString(exception);
        from_version = stream.readInt32(exception);
        version = stream.readInt32(exception);
        keywords = Vector.deserialize(stream, TLGen_EmojiKeyword::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(lang_code);
        stream.writeInt32(from_version);
        stream.writeInt32(version);
        Vector.serialize(stream, keywords);
    }
}
