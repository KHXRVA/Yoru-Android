// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_feed_setForYouSettings extends TLMethod<TLGen_FeedSettings> {
    public static final int constructor = 0xde270467;

    private int flags;
    public String translate_to_lang;
    public ArrayList<String> do_not_translate_langs;

    @Override
    public String getName() {
        return "feed.setForYouSettings";
    }

    @Override
    public TLGen_FeedSettings deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_FeedSettings.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, translate_to_lang != null);
        flags = setFlag(flags, FLAG_1, do_not_translate_langs != null);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(translate_to_lang);
        }
        if (hasFlag(flags, FLAG_1)) {
            Vector.serializeString(stream, do_not_translate_langs);
        }
    }
}
