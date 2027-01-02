// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_OnrampMethodAvailability extends TLObject {
    public static final int constructor = 0x9ec8c6a8;

    private int flags;
    public boolean available;
    public String payment_method;

    public static TLGen_OnrampMethodAvailability TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_OnrampMethodAvailability result = TLGen_OnrampMethodAvailability.constructor != constructor ? null : new TLGen_OnrampMethodAvailability();
        return TLdeserialize("onrampMethodAvailability", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "onrampMethodAvailability";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        available = hasFlag(flags, FLAG_0);
        payment_method = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, available);
        stream.writeInt32(flags);
        stream.writeString(payment_method);
    }
}
