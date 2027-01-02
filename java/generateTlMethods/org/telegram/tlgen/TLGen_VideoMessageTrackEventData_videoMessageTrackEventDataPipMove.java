// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_VideoMessageTrackEventData_videoMessageTrackEventDataPipMove extends TLGen_VideoMessageTrackEventData {
    public static final int constructor = 0xd0f23e7c;

    public int x;
    public int y;

    @Override
    public String getName() {
        return "videoMessageTrackEventDataPipMove";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        x = stream.readInt32(exception);
        y = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(x);
        stream.writeInt32(y);
    }
}
