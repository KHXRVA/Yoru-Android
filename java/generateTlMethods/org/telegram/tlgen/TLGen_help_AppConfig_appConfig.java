// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_help_AppConfig_appConfig extends TLGen_help_AppConfig {
    public static final int constructor = 0xdd18782e;

    public int hash;
    public TLGen_JSONValue config;

    @Override
    public String getName() {
        return "help.appConfig";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        hash = stream.readInt32(exception);
        config = TLGen_JSONValue.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(hash);
        config.serializeToStream(stream);
    }
}
