// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_phone_getCallConfig extends TLMethod<TLGen_DataJSON> {
    public static final int constructor = 0x55451fa9;

    @Override
    public String getName() {
        return "phone.getCallConfig";
    }

    @Override
    public TLGen_DataJSON deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_DataJSON.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
