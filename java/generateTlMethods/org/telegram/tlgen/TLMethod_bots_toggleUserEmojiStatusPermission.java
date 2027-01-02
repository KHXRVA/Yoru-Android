// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_bots_toggleUserEmojiStatusPermission extends TLMethod<TLEnumObject<TLGen_Bool>> {
    public static final int constructor = 0x6de6392;

    public TLGen_InputUser bot;
    public boolean enabled;

    @Override
    public String getName() {
        return "bots.toggleUserEmojiStatusPermission";
    }

    @Override
    public TLEnumObject<TLGen_Bool> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLEnumObject.TLdeserialize(stream, constructor, exception, TLGen_Bool::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        bot.serializeToStream(stream);
        stream.writeBool(enabled);
    }
}
