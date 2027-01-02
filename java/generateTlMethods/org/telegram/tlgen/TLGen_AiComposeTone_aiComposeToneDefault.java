// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_AiComposeTone_aiComposeToneDefault extends TLGen_AiComposeTone {
    public static final int constructor = 0x9bad6414;

    public String tone;

    @Override
    public String getName() {
        return "aiComposeToneDefault";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        tone = stream.readString(exception);
        emoji_id = stream.readInt64(exception);
        title = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(tone);
        stream.writeInt64(emoji_id);
        stream.writeString(title);
    }
}
