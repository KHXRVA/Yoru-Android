// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_messages_ComposedRichMessageWithAI extends TLObject {
    public static final int constructor = 0x4c4537c8;

    public TLGen_RichMessage result;

    public static TLGen_messages_ComposedRichMessageWithAI TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_messages_ComposedRichMessageWithAI result = TLGen_messages_ComposedRichMessageWithAI.constructor != constructor ? null : new TLGen_messages_ComposedRichMessageWithAI();
        return TLdeserialize("messages.composedRichMessageWithAI", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "messages.composedRichMessageWithAI";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        result = TLGen_RichMessage.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        result.serializeToStream(stream);
    }
}
