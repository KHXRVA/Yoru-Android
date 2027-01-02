// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_agent_Providers_providers extends TLGen_agent_Providers {
    public static final int constructor = 0x872297f2;

    public long hash;
    public ArrayList<TLGen_agent_Provider> providers = new ArrayList<>();

    @Override
    public String getName() {
        return "agent.providers";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        hash = stream.readInt64(exception);
        providers = Vector.deserialize(stream, TLGen_agent_Provider::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(hash);
        Vector.serialize(stream, providers);
    }
}
