// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_AiComposeTone_aiComposeTone extends TLGen_AiComposeTone {
    public static final int constructor = 0xcff63ea9;

    private int flags;
    public boolean creator;
    public long id;
    public long access_hash;
    public String slug;
    public String prompt;
    public int installs_count;
    public long author_id;
    public TLGen_AiComposeToneExample example_english;

    @Override
    public String getName() {
        return "aiComposeTone";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        creator = hasFlag(flags, FLAG_0);
        id = stream.readInt64(exception);
        access_hash = stream.readInt64(exception);
        slug = stream.readString(exception);
        title = stream.readString(exception);
        if (hasFlag(flags, FLAG_1)) {
            emoji_id = stream.readInt64(exception);
        }
        if (hasFlag(flags, FLAG_4)) {
            prompt = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_2)) {
            installs_count = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_3)) {
            author_id = stream.readInt64(exception);
        }
        if (hasFlag(flags, FLAG_5)) {
            example_english = TLGen_AiComposeToneExample.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, creator);
        stream.writeInt32(flags);
        stream.writeInt64(id);
        stream.writeInt64(access_hash);
        stream.writeString(slug);
        stream.writeString(title);
        if (hasFlag(flags, FLAG_1)) {
            stream.writeInt64(emoji_id);
        }
        if (hasFlag(flags, FLAG_4)) {
            stream.writeString(prompt);
        }
        if (hasFlag(flags, FLAG_2)) {
            stream.writeInt32(installs_count);
        }
        if (hasFlag(flags, FLAG_3)) {
            stream.writeInt64(author_id);
        }
        if (hasFlag(flags, FLAG_5)) {
            example_english.serializeToStream(stream);
        }
    }
}
