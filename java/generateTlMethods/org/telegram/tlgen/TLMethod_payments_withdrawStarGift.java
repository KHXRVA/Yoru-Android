// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_payments_withdrawStarGift extends TLMethod<TLEnumObject<TLGen_Bool>> {
    public static final int constructor = 0xec2030ae;

    private int flags;
    public boolean keep_on_profile;
    public TLGen_InputSavedStarGift stargift;
    public byte[] tmp_password;

    @Override
    public String getName() {
        return "payments.withdrawStarGift";
    }

    @Override
    public TLEnumObject<TLGen_Bool> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLEnumObject.TLdeserialize(stream, constructor, exception, TLGen_Bool::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, keep_on_profile);
        stream.writeInt32(flags);
        stargift.serializeToStream(stream);
        stream.writeByteArray(tmp_password);
    }
}
