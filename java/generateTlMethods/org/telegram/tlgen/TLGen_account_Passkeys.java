// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_account_Passkeys extends TLObject {
    public static final int constructor = 0xf8e0aa1c;

    public ArrayList<TLGen_Passkey> passkeys = new ArrayList<>();

    public static TLGen_account_Passkeys TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_account_Passkeys result = TLGen_account_Passkeys.constructor != constructor ? null : new TLGen_account_Passkeys();
        return TLdeserialize("account.passkeys", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "account.passkeys";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        passkeys = Vector.deserialize(stream, TLGen_Passkey::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        Vector.serialize(stream, passkeys);
    }
}
