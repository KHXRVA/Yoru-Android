// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_help_getTimezonesList extends TLMethod<TLGen_help_TimezonesList> {
    public static final int constructor = 0x49b30240;

    public int hash;

    @Override
    public String getName() {
        return "help.getTimezonesList";
    }

    @Override
    public TLGen_help_TimezonesList deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_help_TimezonesList.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(hash);
    }
}
