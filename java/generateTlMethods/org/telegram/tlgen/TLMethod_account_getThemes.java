// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_account_getThemes extends TLMethod<TLGen_account_Themes> {
    public static final int constructor = 0x7206e458;

    public String format;
    public long hash;

    @Override
    public String getName() {
        return "account.getThemes";
    }

    @Override
    public TLGen_account_Themes deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_account_Themes.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(format);
        stream.writeInt64(hash);
    }
}
