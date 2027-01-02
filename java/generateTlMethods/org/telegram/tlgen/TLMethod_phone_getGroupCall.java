// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_phone_getGroupCall extends TLMethod<TLGen_phone_GroupCall> {
    public static final int constructor = 0x41845db;

    public TLGen_InputGroupCall call;
    public int limit;

    @Override
    public String getName() {
        return "phone.getGroupCall";
    }

    @Override
    public TLGen_phone_GroupCall deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_phone_GroupCall.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        call.serializeToStream(stream);
        stream.writeInt32(limit);
    }
}
