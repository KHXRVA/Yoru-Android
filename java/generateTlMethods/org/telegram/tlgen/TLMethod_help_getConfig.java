// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_help_getConfig extends TLMethod<TLGen_Config> {
    public static final int constructor = 0xc4f9186b;

    @Override
    public String getName() {
        return "help.getConfig";
    }

    @Override
    public TLGen_Config deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Config.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
