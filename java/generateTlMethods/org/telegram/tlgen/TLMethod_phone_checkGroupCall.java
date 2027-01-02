// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_phone_checkGroupCall extends TLMethod<Vector<Vector.Int>> {
    public static final int constructor = 0xb59cf977;

    public TLGen_InputGroupCall call;
    public ArrayList<Integer> sources = new ArrayList<>();

    @Override
    public String getName() {
        return "phone.checkGroupCall";
    }

    @Override
    public Vector<Vector.Int> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return Vector.TLDeserializeInt(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        call.serializeToStream(stream);
        Vector.serializeInt(stream, sources);
    }
}
