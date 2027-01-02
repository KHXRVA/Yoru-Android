// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;

public final class TLMethod_messages_updateSavedReactionTag extends TLMethod<TLEnumObject<TLGen_Bool>> {
    public static final int constructor = 0x60297dec;

    private int flags;
    public TLRPC.Reaction reaction;
    public String title;

    @Override
    public String getName() {
        return "messages.updateSavedReactionTag";
    }

    @Override
    public TLEnumObject<TLGen_Bool> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLEnumObject.TLdeserialize(stream, constructor, exception, TLGen_Bool::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, title != null);
        stream.writeInt32(flags);
        reaction.serializeToStream(stream);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(title);
        }
    }
}
