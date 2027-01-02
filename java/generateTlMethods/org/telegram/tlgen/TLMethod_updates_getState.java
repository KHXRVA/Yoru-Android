// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_updates_getState extends TLMethod<TLGen_updates_State> {
    public static final int constructor = 0xedd4882a;

    @Override
    public String getName() {
        return "updates.getState";
    }

    @Override
    public TLGen_updates_State deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_updates_State.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
