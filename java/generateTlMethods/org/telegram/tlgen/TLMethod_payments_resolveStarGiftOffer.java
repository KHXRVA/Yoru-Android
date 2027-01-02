// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_payments_resolveStarGiftOffer extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0xe9ce781c;

    private int flags;
    public boolean decline;
    public int offer_msg_id;

    @Override
    public String getName() {
        return "payments.resolveStarGiftOffer";
    }

    @Override
    public TLGen_Updates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Updates.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, decline);
        stream.writeInt32(flags);
        stream.writeInt32(offer_msg_id);
    }
}
