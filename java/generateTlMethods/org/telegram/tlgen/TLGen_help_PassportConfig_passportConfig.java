// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_help_PassportConfig_passportConfig extends TLGen_help_PassportConfig {
    public static final int constructor = 0xa098d6af;

    public int hash;
    public TLGen_DataJSON countries_langs;

    @Override
    public String getName() {
        return "help.passportConfig";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        hash = stream.readInt32(exception);
        countries_langs = TLGen_DataJSON.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(hash);
        countries_langs.serializeToStream(stream);
    }
}
