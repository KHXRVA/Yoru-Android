// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_stars;

public final class TLMethod_payments_sendStarGiftOffer extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0x8fb86b41;

    public int flags;
    public TLGen_InputPeer peer;
    public String slug;
    public TL_stars.StarsAmount price;
    public int duration;
    public long random_id;
    public long allow_paid_stars;

    @Override
    public String getName() {
        return "payments.sendStarGiftOffer";
    }

    @Override
    public TLGen_Updates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Updates.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
        stream.writeString(slug);
        price.serializeToStream(stream);
        stream.writeInt32(duration);
        stream.writeInt64(random_id);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt64(allow_paid_stars);
        }
    }
}
