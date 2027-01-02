// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_payments_withdrawStarsRevenueToWallet extends TLMethod<TLEnumObject<TLGen_Bool>> {
    public static final int constructor = 0x5717e709;

    private int flags;
    public boolean ton;
    public TLGen_InputPeer peer;
    public long amount;
    public byte[] tmp_password;

    @Override
    public String getName() {
        return "payments.withdrawStarsRevenueToWallet";
    }

    @Override
    public TLEnumObject<TLGen_Bool> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLEnumObject.TLdeserialize(stream, constructor, exception, TLGen_Bool::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, ton);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
        if (hasFlag(flags, FLAG_1)) {
            stream.writeInt64(amount);
        }
        stream.writeByteArray(tmp_password);
    }
}
