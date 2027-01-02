// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_toggleBotInAttachMenu extends TLMethod<TLEnumObject<TLGen_Bool>> {
    public static final int constructor = 0x69f59d69;

    private int flags;
    public boolean write_allowed;
    public TLGen_InputUser bot;
    public boolean enabled;

    @Override
    public String getName() {
        return "messages.toggleBotInAttachMenu";
    }

    @Override
    public TLEnumObject<TLGen_Bool> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLEnumObject.TLdeserialize(stream, constructor, exception, TLGen_Bool::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, write_allowed);
        stream.writeInt32(flags);
        bot.serializeToStream(stream);
        stream.writeBool(enabled);
    }
}
