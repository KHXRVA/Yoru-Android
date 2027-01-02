// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

public final class TLMethod_payments_getPremiumGiftCodeOptions extends TLMethod<Vector<TLGen_PremiumGiftCodeOption>> {
    public static final int constructor = 0x2757ba54;

    private int flags;
    public TLGen_InputPeer boost_peer;

    @Override
    public String getName() {
        return "payments.getPremiumGiftCodeOptions";
    }

    @Override
    public Vector<TLGen_PremiumGiftCodeOption> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return Vector.TLDeserialize(stream, constructor, exception, TLGen_PremiumGiftCodeOption::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, boost_peer != null);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_0)) {
            boost_peer.serializeToStream(stream);
        }
    }
}
