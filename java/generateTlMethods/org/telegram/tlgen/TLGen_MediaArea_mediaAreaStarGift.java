// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_MediaArea_mediaAreaStarGift extends TLGen_MediaArea {
    public static final int constructor = 0x5787686d;

    public String slug;

    @Override
    public String getName() {
        return "mediaAreaStarGift";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        coordinates = TLGen_MediaAreaCoordinates.TLdeserialize(stream, stream.readInt32(exception), exception);
        slug = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        coordinates.serializeToStream(stream);
        stream.writeString(slug);
    }
}
