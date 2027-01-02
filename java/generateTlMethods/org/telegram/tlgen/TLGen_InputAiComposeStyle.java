// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_InputAiComposeStyle extends TLObject {
    public static final int constructor = 0xa82101f0;

    private int flags;
    public boolean emojify;
    public boolean proofread;
    public TLGen_InputAiComposeTone tone;
    public String to_lang;

    public static TLGen_InputAiComposeStyle TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_InputAiComposeStyle result = TLGen_InputAiComposeStyle.constructor != constructor ? null : new TLGen_InputAiComposeStyle();
        return TLdeserialize("inputAiComposeStyle", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "inputAiComposeStyle";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        emojify = hasFlag(flags, FLAG_2);
        proofread = hasFlag(flags, FLAG_3);
        if (hasFlag(flags, FLAG_0)) {
            tone = TLGen_InputAiComposeTone.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_1)) {
            to_lang = stream.readString(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_2, emojify);
        flags = setFlag(flags, FLAG_3, proofread);
        flags = setFlag(flags, FLAG_0, tone != null);
        flags = setFlag(flags, FLAG_1, to_lang != null);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_0)) {
            tone.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_1)) {
            stream.writeString(to_lang);
        }
    }
}
