// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

public final class TLGen_messages_ComposedMessageWithAI extends TLObject {
    public static final int constructor = 0x90d7adfa;

    private int flags;
    public TLRPC.TL_textWithEntities result_text;
    public TLRPC.TL_textWithEntities diff_text;

    public static TLGen_messages_ComposedMessageWithAI TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_messages_ComposedMessageWithAI result = TLGen_messages_ComposedMessageWithAI.constructor != constructor ? null : new TLGen_messages_ComposedMessageWithAI();
        return TLdeserialize("messages.composedMessageWithAI", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "messages.composedMessageWithAI";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        result_text = TLRPC.TL_textWithEntities.TLdeserialize(stream, stream.readInt32(exception), exception);
        if (hasFlag(flags, FLAG_0)) {
            diff_text = TLRPC.TL_textWithEntities.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, diff_text != null);
        stream.writeInt32(flags);
        result_text.serializeToStream(stream);
        if (hasFlag(flags, FLAG_0)) {
            diff_text.serializeToStream(stream);
        }
    }
}
