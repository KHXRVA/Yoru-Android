// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_phone_getGroupCallStars extends TLMethod<TLGen_phone_GroupCallStars> {
    public static final int constructor = 0x6f636302;

    public TLGen_InputGroupCall call;

    @Override
    public String getName() {
        return "phone.getGroupCallStars";
    }

    @Override
    public TLGen_phone_GroupCallStars deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_phone_GroupCallStars.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        call.serializeToStream(stream);
    }
}
