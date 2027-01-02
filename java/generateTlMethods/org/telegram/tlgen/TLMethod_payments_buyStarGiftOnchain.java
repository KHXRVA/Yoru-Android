// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;

public final class TLMethod_payments_buyStarGiftOnchain extends TLMethod<TLGen_payments_StarGiftOnchainSalePayload> {
    public static final int constructor = 0x5c76a369;

    private int flags;
    public boolean show_name;
    public String slug;
    public long expected_amount;
    public TLGen_InputPeer peer;
    public TLRPC.TL_textWithEntities message;

    @Override
    public String getName() {
        return "payments.buyStarGiftOnchain";
    }

    @Override
    public TLGen_payments_StarGiftOnchainSalePayload deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_payments_StarGiftOnchainSalePayload.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_2, show_name);
        flags = setFlag(flags, FLAG_0, peer != null);
        flags = setFlag(flags, FLAG_1, message != null);
        stream.writeInt32(flags);
        stream.writeString(slug);
        stream.writeInt64(expected_amount);
        if (hasFlag(flags, FLAG_0)) {
            peer.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_1)) {
            message.serializeToStream(stream);
        }
    }
}
