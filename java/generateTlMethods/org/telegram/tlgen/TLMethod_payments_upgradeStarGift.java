// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_payments_upgradeStarGift extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0xaed6e4f5;

    private int flags;
    public boolean keep_original_details;
    public TLGen_InputSavedStarGift stargift;

    @Override
    public String getName() {
        return "payments.upgradeStarGift";
    }

    @Override
    public TLGen_Updates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Updates.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, keep_original_details);
        stream.writeInt32(flags);
        stargift.serializeToStream(stream);
    }
}
