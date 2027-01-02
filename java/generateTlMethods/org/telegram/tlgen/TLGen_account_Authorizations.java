// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_account_Authorizations extends TLObject {
    public static final int constructor = 0x4bff8ea0;

    public int authorization_ttl_days;
    public ArrayList<TLGen_Authorization> authorizations = new ArrayList<>();

    public static TLGen_account_Authorizations TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_account_Authorizations result = TLGen_account_Authorizations.constructor != constructor ? null : new TLGen_account_Authorizations();
        return TLdeserialize("account.authorizations", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "account.authorizations";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        authorization_ttl_days = stream.readInt32(exception);
        authorizations = Vector.deserialize(stream, TLGen_Authorization::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(authorization_ttl_days);
        Vector.serialize(stream, authorizations);
    }
}
