// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;

public final class TLGen_InputFeedPost_inputFeedPostText extends TLGen_InputFeedPost {
    public static final int constructor = 0xebbccfce;

    public TLRPC.TL_textWithEntities text;

    @Override
    public String getName() {
        return "inputFeedPostText";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        text = TLRPC.TL_textWithEntities.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        text.serializeToStream(stream);
    }
}
