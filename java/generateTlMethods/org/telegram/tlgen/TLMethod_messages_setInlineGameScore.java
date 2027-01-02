// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_setInlineGameScore extends TLMethod<TLEnumObject<TLGen_Bool>> {
    public static final int constructor = 0x15ad9f64;

    private int flags;
    public boolean edit_message;
    public boolean force;
    public TLGen_InputBotInlineMessageID id;
    public TLGen_InputUser user_id;
    public int score;

    @Override
    public String getName() {
        return "messages.setInlineGameScore";
    }

    @Override
    public TLEnumObject<TLGen_Bool> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLEnumObject.TLdeserialize(stream, constructor, exception, TLGen_Bool::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, edit_message);
        flags = setFlag(flags, FLAG_1, force);
        stream.writeInt32(flags);
        id.serializeToStream(stream);
        user_id.serializeToStream(stream);
        stream.writeInt32(score);
    }
}
