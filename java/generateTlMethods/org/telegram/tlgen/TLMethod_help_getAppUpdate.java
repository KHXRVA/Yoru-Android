// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_help_getAppUpdate extends TLMethod<TLGen_help_AppUpdate> {
    public static final int constructor = 0x522d5a7d;

    public String source;

    @Override
    public String getName() {
        return "help.getAppUpdate";
    }

    @Override
    public TLGen_help_AppUpdate deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_help_AppUpdate.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(source);
    }
}
