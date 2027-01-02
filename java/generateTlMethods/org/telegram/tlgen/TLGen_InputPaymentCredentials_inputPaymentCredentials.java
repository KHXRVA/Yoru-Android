// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_InputPaymentCredentials_inputPaymentCredentials extends TLGen_InputPaymentCredentials {
    public static final int constructor = 0x3417d728;

    private int flags;

    @Override
    public String getName() {
        return "inputPaymentCredentials";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        save = hasFlag(flags, FLAG_0);
        data = TLGen_DataJSON.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, save);
        stream.writeInt32(flags);
        data.serializeToStream(stream);
    }
}
