// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_account_WebAuthorizations extends TLObject {
    public static final int constructor = 0xed56c9fc;

    public ArrayList<TLGen_WebAuthorization> authorizations = new ArrayList<>();
    public ArrayList<TLGen_User> users = new ArrayList<>();

    public static TLGen_account_WebAuthorizations TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_account_WebAuthorizations result = TLGen_account_WebAuthorizations.constructor != constructor ? null : new TLGen_account_WebAuthorizations();
        return TLdeserialize("account.webAuthorizations", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "account.webAuthorizations";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        authorizations = Vector.deserialize(stream, TLGen_WebAuthorization::TLdeserialize, exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        Vector.serialize(stream, authorizations);
        Vector.serialize(stream, users);
    }
}
