// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_Update_updateDeleteGroupCallMessages extends TLGen_Update {
    public static final int constructor = 0x3e85e92c;

    public TLGen_InputGroupCall call;
    public ArrayList<Integer> messages = new ArrayList<>();

    @Override
    public String getName() {
        return "updateDeleteGroupCallMessages";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        call = TLGen_InputGroupCall.TLdeserialize(stream, stream.readInt32(exception), exception);
        messages = Vector.deserializeInt(stream, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        call.serializeToStream(stream);
        Vector.serializeInt(stream, messages);
    }
}
