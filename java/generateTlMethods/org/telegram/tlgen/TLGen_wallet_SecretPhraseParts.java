// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_wallet_SecretPhraseParts extends TLObject {
    public static final int constructor = 0xe6d0ef01;

    public String token;
    public ArrayList<Integer> dcs = new ArrayList<>();

    public static TLGen_wallet_SecretPhraseParts TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_wallet_SecretPhraseParts result = TLGen_wallet_SecretPhraseParts.constructor != constructor ? null : new TLGen_wallet_SecretPhraseParts();
        return TLdeserialize("wallet.secretPhraseParts", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "wallet.secretPhraseParts";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        token = stream.readString(exception);
        dcs = Vector.deserializeInt(stream, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(token);
        Vector.serializeInt(stream, dcs);
    }
}
