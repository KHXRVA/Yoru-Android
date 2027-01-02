// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_agent_disconnect extends TLMethod<TLGen_agent_Settings> {
    public static final int constructor = 0x9abcf719;

    public String provider;

    @Override
    public String getName() {
        return "agent.disconnect";
    }

    @Override
    public TLGen_agent_Settings deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_agent_Settings.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(provider);
    }
}
