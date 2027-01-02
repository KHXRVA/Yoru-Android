// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_bots_setBotMenuButton extends TLMethod<TLEnumObject<TLGen_Bool>> {
    public static final int constructor = 0x4504d54f;

    public TLGen_InputUser user_id;
    public TLGen_BotMenuButton button;

    @Override
    public String getName() {
        return "bots.setBotMenuButton";
    }

    @Override
    public TLEnumObject<TLGen_Bool> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLEnumObject.TLdeserialize(stream, constructor, exception, TLGen_Bool::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        user_id.serializeToStream(stream);
        button.serializeToStream(stream);
    }
}
