// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_auth_Authorization_authorizationSignUpRequired extends TLGen_auth_Authorization {
    public static final int constructor = 0x44747e9a;

    private int flags;
    public boolean sim_check_required;
    public TLGen_help_TermsOfService terms_of_service;

    @Override
    public String getName() {
        return "auth.authorizationSignUpRequired";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        sim_check_required = hasFlag(flags, FLAG_1);
        if (hasFlag(flags, FLAG_0)) {
            terms_of_service = TLGen_help_TermsOfService.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_1, sim_check_required);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_0)) {
            terms_of_service.serializeToStream(stream);
        }
    }
}
