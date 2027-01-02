// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_MediaArea_mediaAreaWeather extends TLGen_MediaArea {
    public static final int constructor = 0x49a6549c;

    public String emoji;
    public double temperature_c;
    public int color;

    @Override
    public String getName() {
        return "mediaAreaWeather";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        coordinates = TLGen_MediaAreaCoordinates.TLdeserialize(stream, stream.readInt32(exception), exception);
        emoji = stream.readString(exception);
        temperature_c = stream.readDouble(exception);
        color = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        coordinates.serializeToStream(stream);
        stream.writeString(emoji);
        stream.writeDouble(temperature_c);
        stream.writeInt32(color);
    }
}
