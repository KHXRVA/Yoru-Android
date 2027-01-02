// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public class TLGen_DraftMessage_draftMessageEmpty extends TLGen_DraftMessage {
    public static final int constructor = 0x22c44bc8;

    @Override
    public String getName() {
        return "draftMessageEmpty";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_0)) {
            date = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_1)) {
            ai_style = TLGen_InputAiComposeStyle.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_1, ai_style != null);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt32(date);
        }
        if (hasFlag(flags, FLAG_1)) {
            ai_style.serializeToStream(stream);
        }
    }
}
