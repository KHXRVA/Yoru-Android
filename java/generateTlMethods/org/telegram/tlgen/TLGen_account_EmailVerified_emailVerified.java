// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_account_EmailVerified_emailVerified extends TLGen_account_EmailVerified {
    public static final int constructor = 0x2b96cd1b;

    public String email;

    @Override
    public String getName() {
        return "account.emailVerified";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        email = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(email);
    }
}
