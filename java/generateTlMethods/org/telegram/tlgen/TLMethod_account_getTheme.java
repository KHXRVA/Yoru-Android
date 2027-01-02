// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;

public final class TLMethod_account_getTheme extends TLMethod<TLRPC.TL_theme> {
    public static final int constructor = 0x3a5869ec;

    public String format;
    public TLGen_InputTheme theme;

    @Override
    public String getName() {
        return "account.getTheme";
    }

    @Override
    public TLRPC.TL_theme deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLRPC.TL_theme.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(format);
        theme.serializeToStream(stream);
    }
}
