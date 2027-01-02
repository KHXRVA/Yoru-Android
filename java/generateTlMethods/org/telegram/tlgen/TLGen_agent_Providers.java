// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_agent_Providers extends TLObject {
    public static TLGen_agent_Providers TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("agent.Providers", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_agent_Providers fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_agent_Providers_providers.constructor:
                return new TLGen_agent_Providers_providers();
            case TLGen_agent_Providers_providersNotModified.constructor:
                return new TLGen_agent_Providers_providersNotModified();
        }
        return null;
    }
}
