// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updateLangPackTooLong extends TLGen_Update {
    public static final int constructor = 0x46560264;

    public String lang_code;

    @Override
    public String getName() {
        return "updateLangPackTooLong";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        lang_code = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(lang_code);
    }
}
