// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updateAgentSettings extends TLGen_Update {
    public static final int constructor = 0xba97db77;

    public TLGen_agent_Settings settings;

    @Override
    public String getName() {
        return "updateAgentSettings";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        settings = TLGen_agent_Settings.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        settings.serializeToStream(stream);
    }
}
