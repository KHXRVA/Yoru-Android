// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_feed_translatePosts extends TLMethod<TLGen_messages_TranslatedText> {
    public static final int constructor = 0xe6d7795e;

    public ArrayList<TLGen_InputFeedPost> posts = new ArrayList<>();
    public String to_lang;

    @Override
    public String getName() {
        return "feed.translatePosts";
    }

    @Override
    public TLGen_messages_TranslatedText deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_TranslatedText.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        Vector.serialize(stream, posts);
        stream.writeString(to_lang);
    }
}
