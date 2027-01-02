// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_help_PassportConfig extends TLObject {
    public static TLGen_help_PassportConfig TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("help.PassportConfig", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_help_PassportConfig fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_help_PassportConfig_passportConfig.constructor:
                return new TLGen_help_PassportConfig_passportConfig();
            case TLGen_help_PassportConfig_passportConfigNotModified.constructor:
                return new TLGen_help_PassportConfig_passportConfigNotModified();
        }
        return null;
    }
}
