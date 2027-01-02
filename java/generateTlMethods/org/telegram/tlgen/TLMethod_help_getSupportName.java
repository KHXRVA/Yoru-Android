// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_help_getSupportName extends TLMethod<TLGen_help_SupportName> {
    public static final int constructor = 0xd360e72c;

    @Override
    public String getName() {
        return "help.getSupportName";
    }

    @Override
    public TLGen_help_SupportName deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_help_SupportName.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
