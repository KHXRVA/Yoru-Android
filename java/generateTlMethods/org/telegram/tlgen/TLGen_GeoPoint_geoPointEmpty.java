// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_GeoPoint_geoPointEmpty extends TLGen_GeoPoint {
    public static final int constructor = 0x1117dd5f;

    @Override
    public String getName() {
        return "geoPointEmpty";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
