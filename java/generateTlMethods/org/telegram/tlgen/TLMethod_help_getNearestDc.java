// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_help_getNearestDc extends TLMethod<TLGen_NearestDc> {
    public static final int constructor = 0x1fb33026;

    @Override
    public String getName() {
        return "help.getNearestDc";
    }

    @Override
    public TLGen_NearestDc deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_NearestDc.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
