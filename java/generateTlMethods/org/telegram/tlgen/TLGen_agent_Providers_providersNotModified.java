// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_agent_Providers_providersNotModified extends TLGen_agent_Providers {
    public static final int constructor = 0x43f756ad;

    @Override
    public String getName() {
        return "agent.providersNotModified";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
