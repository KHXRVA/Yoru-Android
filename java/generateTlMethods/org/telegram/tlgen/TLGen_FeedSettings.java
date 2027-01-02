// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_FeedSettings extends TLObject {
    public static final int constructor = 0x721251fe;

    private int flags;
    public boolean exclude_archive;
    public boolean open_added;
    public boolean expanded_view;
    public ArrayList<Integer> filter_ids = new ArrayList<>();
    public String for_you_translate_to_lang;
    public ArrayList<String> for_you_do_not_translate_langs;

    public static TLGen_FeedSettings TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_FeedSettings result = TLGen_FeedSettings.constructor != constructor ? null : new TLGen_FeedSettings();
        return TLdeserialize("feedSettings", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "feedSettings";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        exclude_archive = hasFlag(flags, FLAG_0);
        open_added = hasFlag(flags, FLAG_1);
        expanded_view = hasFlag(flags, FLAG_4);
        filter_ids = Vector.deserializeInt(stream, exception);
        if (hasFlag(flags, FLAG_2)) {
            for_you_translate_to_lang = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_3)) {
            for_you_do_not_translate_langs = Vector.deserializeString(stream, exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, exclude_archive);
        flags = setFlag(flags, FLAG_1, open_added);
        flags = setFlag(flags, FLAG_4, expanded_view);
        flags = setFlag(flags, FLAG_2, for_you_translate_to_lang != null);
        flags = setFlag(flags, FLAG_3, for_you_do_not_translate_langs != null);
        stream.writeInt32(flags);
        Vector.serializeInt(stream, filter_ids);
        if (hasFlag(flags, FLAG_2)) {
            stream.writeString(for_you_translate_to_lang);
        }
        if (hasFlag(flags, FLAG_3)) {
            Vector.serializeString(stream, for_you_do_not_translate_langs);
        }
    }
}
