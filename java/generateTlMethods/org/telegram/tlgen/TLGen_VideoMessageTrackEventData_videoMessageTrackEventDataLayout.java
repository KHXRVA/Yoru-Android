// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_VideoMessageTrackEventData_videoMessageTrackEventDataLayout extends TLGen_VideoMessageTrackEventData {
    public static final int constructor = 0x5617ad8a;

    private int flags;
    public boolean swapped;
    public boolean pip;

    @Override
    public String getName() {
        return "videoMessageTrackEventDataLayout";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        swapped = hasFlag(flags, FLAG_0);
        pip = hasFlag(flags, FLAG_1);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, swapped);
        flags = setFlag(flags, FLAG_1, pip);
        stream.writeInt32(flags);
    }
}
