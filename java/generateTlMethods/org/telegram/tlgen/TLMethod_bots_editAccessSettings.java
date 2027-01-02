// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_bots_editAccessSettings extends TLMethod<TLEnumObject<TLGen_Bool>> {
    public static final int constructor = 0x31813cd8;

    private int flags;
    public boolean restricted;
    public TLGen_InputUser bot;
    public ArrayList<TLGen_InputUser> add_users;

    @Override
    public String getName() {
        return "bots.editAccessSettings";
    }

    @Override
    public TLEnumObject<TLGen_Bool> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLEnumObject.TLdeserialize(stream, constructor, exception, TLGen_Bool::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, restricted);
        flags = setFlag(flags, FLAG_1, add_users != null);
        stream.writeInt32(flags);
        bot.serializeToStream(stream);
        if (hasFlag(flags, FLAG_1)) {
            Vector.serialize(stream, add_users);
        }
    }
}
