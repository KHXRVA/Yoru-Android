// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_Update_updateDialogFilterOrder extends TLGen_Update {
    public static final int constructor = 0xa5d72105;

    public ArrayList<Integer> order = new ArrayList<>();

    @Override
    public String getName() {
        return "updateDialogFilterOrder";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        order = Vector.deserializeInt(stream, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        Vector.serializeInt(stream, order);
    }
}
