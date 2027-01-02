// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_EmojiLanguage extends TLObject {
    public static final int constructor = 0xb3fb5361;

    public String lang_code;

    public static TLGen_EmojiLanguage TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_EmojiLanguage result = TLGen_EmojiLanguage.constructor != constructor ? null : new TLGen_EmojiLanguage();
        return TLdeserialize("emojiLanguage", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "emojiLanguage";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        lang_code = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(lang_code);
    }
}
