// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_help_getAppConfig extends TLMethod<TLGen_help_AppConfig> {
    public static final int constructor = 0x61e3f854;

    public int hash;

    @Override
    public String getName() {
        return "help.getAppConfig";
    }

    @Override
    public TLGen_help_AppConfig deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_help_AppConfig.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(hash);
    }
}
