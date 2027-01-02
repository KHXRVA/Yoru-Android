// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_InputCheckPasswordSRP_inputCheckPasswordSRP extends TLGen_InputCheckPasswordSRP {
    public static final int constructor = 0xd27ff082;

    public long srp_id;
    public byte[] A;
    public byte[] M1;

    @Override
    public String getName() {
        return "inputCheckPasswordSRP";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        srp_id = stream.readInt64(exception);
        A = stream.readByteArray(exception);
        M1 = stream.readByteArray(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(srp_id);
        stream.writeByteArray(A);
        stream.writeByteArray(M1);
    }
}
