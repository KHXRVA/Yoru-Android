// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_aicompose_updateTone extends TLMethod<TLGen_AiComposeTone> {
    public static final int constructor = 0x903bcf59;

    public int flags;
    public TLGen_InputAiComposeTone tone;
    public boolean display_author;
    public long emoji_id;
    public String title;
    public String prompt;

    @Override
    public String getName() {
        return "aicompose.updateTone";
    }

    @Override
    public TLGen_AiComposeTone deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_AiComposeTone.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_2, title != null);
        flags = setFlag(flags, FLAG_3, prompt != null);
        stream.writeInt32(flags);
        tone.serializeToStream(stream);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeBool(display_author);
        }
        if (hasFlag(flags, FLAG_1)) {
            stream.writeInt64(emoji_id);
        }
        if (hasFlag(flags, FLAG_2)) {
            stream.writeString(title);
        }
        if (hasFlag(flags, FLAG_3)) {
            stream.writeString(prompt);
        }
    }
}
