// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_composeRichMessageWithAI extends TLMethod<TLGen_messages_ComposedRichMessageWithAI> {
    public static final int constructor = 0x8d7ae6af;

    private int flags;
    public boolean proofread;
    public boolean emojify;
    public TLGen_InputRichMessage text;
    public String translate_to_lang;
    public TLGen_InputAiComposeTone tone;

    @Override
    public String getName() {
        return "messages.composeRichMessageWithAI";
    }

    @Override
    public TLGen_messages_ComposedRichMessageWithAI deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_ComposedRichMessageWithAI.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, proofread);
        flags = setFlag(flags, FLAG_3, emojify);
        flags = setFlag(flags, FLAG_4, text != null);
        flags = setFlag(flags, FLAG_1, translate_to_lang != null);
        flags = setFlag(flags, FLAG_2, tone != null);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_4)) {
            text.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_1)) {
            stream.writeString(translate_to_lang);
        }
        if (hasFlag(flags, FLAG_2)) {
            tone.serializeToStream(stream);
        }
    }
}
