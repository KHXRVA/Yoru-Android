// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;

public final class TLGen_Update_updateTheme extends TLGen_Update {
    public static final int constructor = 0x8216fba3;

    public TLRPC.TL_theme theme;

    @Override
    public String getName() {
        return "updateTheme";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        theme = TLRPC.TL_theme.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        theme.serializeToStream(stream);
    }
}
