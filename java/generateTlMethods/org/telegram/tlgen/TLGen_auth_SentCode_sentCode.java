// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_auth_SentCode_sentCode extends TLGen_auth_SentCode {
    public static final int constructor = 0x5e002502;

    private int flags;

    @Override
    public String getName() {
        return "auth.sentCode";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        type = TLGen_auth_SentCodeType.TLdeserialize(stream, stream.readInt32(exception), exception);
        phone_code_hash = stream.readString(exception);
        if (hasFlag(flags, FLAG_1)) {
            next_type = TLGen_auth_CodeType.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_2)) {
            timeout = stream.readInt32(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        type.serializeToStream(stream);
        stream.writeString(phone_code_hash);
        if (hasFlag(flags, FLAG_1)) {
            next_type.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_2)) {
            stream.writeInt32(timeout);
        }
    }
}
