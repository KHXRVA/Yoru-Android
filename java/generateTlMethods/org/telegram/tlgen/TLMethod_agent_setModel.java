// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_agent_setModel extends TLMethod<TLGen_agent_Settings> {
    public static final int constructor = 0x217e5447;

    public String model;

    @Override
    public String getName() {
        return "agent.setModel";
    }

    @Override
    public TLGen_agent_Settings deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_agent_Settings.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(model);
    }
}
