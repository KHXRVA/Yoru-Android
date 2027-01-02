// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_InputGeoPoint_inputGeoPointEmpty extends TLGen_InputGeoPoint {
    public static final int constructor = 0xe4c123d6;

    @Override
    public String getName() {
        return "inputGeoPointEmpty";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
