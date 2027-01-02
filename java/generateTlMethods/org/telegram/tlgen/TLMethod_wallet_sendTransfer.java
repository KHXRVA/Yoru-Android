// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_wallet_sendTransfer extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0xd9e5d9e2;

    private int flags;
    public byte[] data_normal;
    public byte[] data_gasless;
    public TLGen_InputUser user_id;
    public long random_id;
    public String gaslessMessageBodyHash;
    public String normalMessageBodyHash;

    @Override
    public String getName() {
        return "wallet.sendTransfer";
    }

    @Override
    public TLGen_Updates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Updates.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, data_gasless != null);
        stream.writeInt32(flags);
        stream.writeByteArray(data_normal);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeByteArray(data_gasless);
        }
        user_id.serializeToStream(stream);
        stream.writeInt64(random_id);
    }
}
