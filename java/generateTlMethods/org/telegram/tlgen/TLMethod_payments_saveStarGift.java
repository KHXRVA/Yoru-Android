// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_payments_saveStarGift extends TLMethod<TLEnumObject<TLGen_Bool>> {
    public static final int constructor = 0x2a2a697c;

    private int flags;
    public boolean unsave;
    public TLGen_InputSavedStarGift stargift;

    @Override
    public String getName() {
        return "payments.saveStarGift";
    }

    @Override
    public TLEnumObject<TLGen_Bool> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLEnumObject.TLdeserialize(stream, constructor, exception, TLGen_Bool::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, unsave);
        stream.writeInt32(flags);
        stargift.serializeToStream(stream);
    }
}
