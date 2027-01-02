// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_aicompose_createTone extends TLMethod<TLGen_AiComposeTone> {
    public static final int constructor = 0x4aa83913;

    private int flags;
    public boolean display_author;
    public long emoji_id;
    public String title;
    public String prompt;

    @Override
    public String getName() {
        return "aicompose.createTone";
    }

    @Override
    public TLGen_AiComposeTone deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_AiComposeTone.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, display_author);
        stream.writeInt32(flags);
        stream.writeInt64(emoji_id);
        stream.writeString(title);
        stream.writeString(prompt);
    }
}
