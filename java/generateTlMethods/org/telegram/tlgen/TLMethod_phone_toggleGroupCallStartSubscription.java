// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_phone_toggleGroupCallStartSubscription extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0x219c34e6;

    public TLGen_InputGroupCall call;
    public boolean subscribed;

    @Override
    public String getName() {
        return "phone.toggleGroupCallStartSubscription";
    }

    @Override
    public TLGen_Updates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Updates.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        call.serializeToStream(stream);
        stream.writeBool(subscribed);
    }
}
