// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_auth_LoginToken_loginTokenMigrateTo extends TLGen_auth_LoginToken {
    public static final int constructor = 0x68e9916;

    public int dc_id;
    public byte[] token;

    @Override
    public String getName() {
        return "auth.loginTokenMigrateTo";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        dc_id = stream.readInt32(exception);
        token = stream.readByteArray(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(dc_id);
        stream.writeByteArray(token);
    }
}
