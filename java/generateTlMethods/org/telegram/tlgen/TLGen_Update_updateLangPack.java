// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updateLangPack extends TLGen_Update {
    public static final int constructor = 0x56022f4d;

    public TLGen_LangPackDifference difference;

    @Override
    public String getName() {
        return "updateLangPack";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        difference = TLGen_LangPackDifference.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        difference.serializeToStream(stream);
    }
}
