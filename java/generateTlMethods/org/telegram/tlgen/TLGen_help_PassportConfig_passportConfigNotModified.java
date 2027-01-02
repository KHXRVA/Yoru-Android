// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_help_PassportConfig_passportConfigNotModified extends TLGen_help_PassportConfig {
    public static final int constructor = 0xbfb9f457;

    @Override
    public String getName() {
        return "help.passportConfigNotModified";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
