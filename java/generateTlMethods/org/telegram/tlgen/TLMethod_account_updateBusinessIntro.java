// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_account_updateBusinessIntro extends TLMethod<TLEnumObject<TLGen_Bool>> {
    public static final int constructor = 0xa614d034;

    private int flags;
    public TLGen_InputBusinessIntro intro;

    @Override
    public String getName() {
        return "account.updateBusinessIntro";
    }

    @Override
    public TLEnumObject<TLGen_Bool> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLEnumObject.TLdeserialize(stream, constructor, exception, TLGen_Bool::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, intro != null);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_0)) {
            intro.serializeToStream(stream);
        }
    }
}
