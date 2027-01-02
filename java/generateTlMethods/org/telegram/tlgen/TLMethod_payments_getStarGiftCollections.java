// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_payments_getStarGiftCollections extends TLMethod<TLGen_payments_StarGiftCollections> {
    public static final int constructor = 0x981b91dd;

    public TLGen_InputPeer peer;
    public long hash;

    @Override
    public String getName() {
        return "payments.getStarGiftCollections";
    }

    @Override
    public TLGen_payments_StarGiftCollections deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_payments_StarGiftCollections.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
        stream.writeInt64(hash);
    }
}
