// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_payments_depositStarGift extends TLMethod<TLGen_payments_StarGiftDepositPayload> {
    public static final int constructor = 0xc0a2ea9f;

    private int flags;
    public boolean hide_sender;
    public TLGen_InputPeer peer;
    public String slug;

    @Override
    public String getName() {
        return "payments.depositStarGift";
    }

    @Override
    public TLGen_payments_StarGiftDepositPayload deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_payments_StarGiftDepositPayload.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, hide_sender);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
        stream.writeString(slug);
    }
}
