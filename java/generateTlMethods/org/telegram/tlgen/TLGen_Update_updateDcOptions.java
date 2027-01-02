// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_Update_updateDcOptions extends TLGen_Update {
    public static final int constructor = 0x8e5e9873;

    public ArrayList<TLGen_DcOption> dc_options = new ArrayList<>();

    @Override
    public String getName() {
        return "updateDcOptions";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        dc_options = Vector.deserialize(stream, TLGen_DcOption::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        Vector.serialize(stream, dc_options);
    }
}
