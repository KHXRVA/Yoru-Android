// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_payments_transferStarGift extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0x7f18176a;

    public TLGen_InputSavedStarGift stargift;
    public TLGen_InputPeer to_id;

    @Override
    public String getName() {
        return "payments.transferStarGift";
    }

    @Override
    public TLGen_Updates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Updates.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stargift.serializeToStream(stream);
        to_id.serializeToStream(stream);
    }
}
