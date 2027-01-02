// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;

public final class TLMethod_messages_composeMessageWithAI extends TLMethod<TLGen_messages_ComposedMessageWithAI> {
    public static final int constructor = 0xdaecc589;

    private int flags;
    public boolean proofread;
    public boolean emojify;
    public TLRPC.TL_textWithEntities text;
    public String translate_to_lang;
    public TLGen_InputAiComposeTone tone;

    @Override
    public String getName() {
        return "messages.composeMessageWithAI";
    }

    @Override
    public TLGen_messages_ComposedMessageWithAI deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_ComposedMessageWithAI.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, proofread);
        flags = setFlag(flags, FLAG_3, emojify);
        flags = setFlag(flags, FLAG_1, translate_to_lang != null);
        flags = setFlag(flags, FLAG_2, tone != null);
        stream.writeInt32(flags);
        text.serializeToStream(stream);
        if (hasFlag(flags, FLAG_1)) {
            stream.writeString(translate_to_lang);
        }
        if (hasFlag(flags, FLAG_2)) {
            tone.serializeToStream(stream);
        }
    }
}
