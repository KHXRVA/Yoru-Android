// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_account_EmailVerified_emailVerifiedLogin extends TLGen_account_EmailVerified {
    public static final int constructor = 0xe1bb0d61;

    public String email;
    public TLGen_auth_SentCode sent_code;

    @Override
    public String getName() {
        return "account.emailVerifiedLogin";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        email = stream.readString(exception);
        sent_code = TLGen_auth_SentCode.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(email);
        sent_code.serializeToStream(stream);
    }
}
