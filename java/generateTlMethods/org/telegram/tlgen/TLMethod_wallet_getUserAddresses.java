// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_wallet_getUserAddresses extends TLMethod<TLGen_wallet_UserAddresses> {
    public static final int constructor = 0x5275dfdd;

    private int flags;
    public boolean force;
    public ArrayList<TLGen_InputUser> id = new ArrayList<>();
    public ArrayList<String> addresses = new ArrayList<>();

    @Override
    public String getName() {
        return "wallet.getUserAddresses";
    }

    @Override
    public TLGen_wallet_UserAddresses deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_wallet_UserAddresses.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, force);
        stream.writeInt32(flags);
        Vector.serialize(stream, id);
        Vector.serializeString(stream, addresses);
    }
}
