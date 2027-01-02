// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_auth_SentCodeType_sentCodeTypeEmailCode extends TLGen_auth_SentCodeType {
    public static final int constructor = 0xf450f59b;

    private int flags;
    public boolean apple_signin_allowed;

    @Override
    public String getName() {
        return "auth.sentCodeTypeEmailCode";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        apple_signin_allowed = hasFlag(flags, FLAG_0);
        google_signin_allowed = hasFlag(flags, FLAG_1);
        email_pattern = stream.readString(exception);
        length = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_3)) {
            reset_available_period = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_4)) {
            reset_pending_date = stream.readInt32(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, apple_signin_allowed);
        flags = setFlag(flags, FLAG_1, google_signin_allowed);
        stream.writeInt32(flags);
        stream.writeString(email_pattern);
        stream.writeInt32(length);
        if (hasFlag(flags, FLAG_3)) {
            stream.writeInt32(reset_available_period);
        }
        if (hasFlag(flags, FLAG_4)) {
            stream.writeInt32(reset_pending_date);
        }
    }
}
