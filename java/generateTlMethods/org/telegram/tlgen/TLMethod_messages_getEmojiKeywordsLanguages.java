// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_messages_getEmojiKeywordsLanguages extends TLMethod<Vector<TLGen_EmojiLanguage>> {
    public static final int constructor = 0x4e9963b2;

    public ArrayList<String> lang_codes = new ArrayList<>();

    @Override
    public String getName() {
        return "messages.getEmojiKeywordsLanguages";
    }

    @Override
    public Vector<TLGen_EmojiLanguage> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return Vector.TLDeserialize(stream, constructor, exception, TLGen_EmojiLanguage::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        Vector.serializeString(stream, lang_codes);
    }
}
