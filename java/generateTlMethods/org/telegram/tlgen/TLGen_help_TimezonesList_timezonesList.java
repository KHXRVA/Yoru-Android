// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

public final class TLGen_help_TimezonesList_timezonesList extends TLGen_help_TimezonesList {
    public static final int constructor = 0x7b74ed71;

    @Override
    public String getName() {
        return "help.timezonesList";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        timezones = Vector.deserialize(stream, TLGen_Timezone::TLdeserialize, exception);
        hash = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        Vector.serialize(stream, timezones);
        stream.writeInt32(hash);
    }
}
