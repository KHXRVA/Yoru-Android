// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_help_getSupport extends TLMethod<TLGen_help_Support> {
    public static final int constructor = 0x9cdf08cd;

    @Override
    public String getName() {
        return "help.getSupport";
    }

    @Override
    public TLGen_help_Support deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_help_Support.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
