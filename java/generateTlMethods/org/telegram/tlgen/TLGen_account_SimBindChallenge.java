// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_account_SimBindChallenge extends TLObject {
    public static final int constructor = 0x7a0a14f5;

    public String token;
    public int expires;
    public ArrayList<String> numbers = new ArrayList<>();

    public static TLGen_account_SimBindChallenge TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_account_SimBindChallenge result = TLGen_account_SimBindChallenge.constructor != constructor ? null : new TLGen_account_SimBindChallenge();
        return TLdeserialize("account.simBindChallenge", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "account.simBindChallenge";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        token = stream.readString(exception);
        expires = stream.readInt32(exception);
        numbers = Vector.deserializeString(stream, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(token);
        stream.writeInt32(expires);
        Vector.serializeString(stream, numbers);
    }
}
