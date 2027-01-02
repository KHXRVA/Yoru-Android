// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_account_reportSimState extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0x3e968b8;

    private int flags;
    public boolean sim_present;
    public boolean sim_changed;
    public TLGen_InputSimInfo sim;

    @Override
    public String getName() {
        return "account.reportSimState";
    }

    @Override
    public TLGen_Updates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Updates.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, sim_present);
        flags = setFlag(flags, FLAG_1, sim_changed);
        flags = setFlag(flags, FLAG_2, sim != null);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_2)) {
            sim.serializeToStream(stream);
        }
    }
}
