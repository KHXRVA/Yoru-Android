// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

public final class TLMethod_wallet_getBackupHolderDcs extends TLMethod<Vector<TLGen_wallet_HolderDc>> {
    public static final int constructor = 0xd179d494;

    @Override
    public String getName() {
        return "wallet.getBackupHolderDcs";
    }

    @Override
    public Vector<TLGen_wallet_HolderDc> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return Vector.TLDeserialize(stream, constructor, exception, TLGen_wallet_HolderDc::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
