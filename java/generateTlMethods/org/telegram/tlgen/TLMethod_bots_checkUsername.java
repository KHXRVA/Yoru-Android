// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_bots_checkUsername extends TLMethod<TLEnumObject<TLGen_Bool>> {
    public static final int constructor = 0xe3ac4c61;

    private int flags;
    public boolean additional;
    public String username;

    @Override
    public String getName() {
        return "bots.checkUsername";
    }

    @Override
    public TLEnumObject<TLGen_Bool> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLEnumObject.TLdeserialize(stream, constructor, exception, TLGen_Bool::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, additional);
        stream.writeInt32(flags);
        stream.writeString(username);
    }
}
