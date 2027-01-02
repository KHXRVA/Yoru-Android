// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_help_TimezonesList_timezonesListNotModified extends TLGen_help_TimezonesList {
    public static final int constructor = 0x970708cc;

    @Override
    public String getName() {
        return "help.timezonesListNotModified";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
