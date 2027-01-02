// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_WalletOwnershipProof extends TLObject {
    public static final int constructor = 0x60bccb0d;

    public int timestamp;
    public byte[] signature;

    public static TLGen_WalletOwnershipProof TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_WalletOwnershipProof result = TLGen_WalletOwnershipProof.constructor != constructor ? null : new TLGen_WalletOwnershipProof();
        return TLdeserialize("walletOwnershipProof", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "walletOwnershipProof";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        timestamp = stream.readInt32(exception);
        signature = stream.readByteArray(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(timestamp);
        stream.writeByteArray(signature);
    }
}
