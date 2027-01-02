// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_messages_DhConfig extends TLObject {
    public byte[] random;
    public int g;
    public byte[] p;
    public int version;

    public static TLGen_messages_DhConfig TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("messages.DhConfig", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_messages_DhConfig fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_messages_DhConfig_dhConfig.constructor:
                return new TLGen_messages_DhConfig_dhConfig();
            case TLGen_messages_DhConfig_dhConfigNotModified.constructor:
                return new TLGen_messages_DhConfig_dhConfigNotModified();
        }
        return null;
    }
}
