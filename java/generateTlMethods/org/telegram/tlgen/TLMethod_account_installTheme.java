// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_account_installTheme extends TLMethod<TLEnumObject<TLGen_Bool>> {
    public static final int constructor = 0xc727bb3b;

    private int flags;
    public boolean dark;
    public TLGen_InputTheme theme;
    public String format;
    public TLGen_BaseTheme base_theme;

    @Override
    public String getName() {
        return "account.installTheme";
    }

    @Override
    public TLEnumObject<TLGen_Bool> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLEnumObject.TLdeserialize(stream, constructor, exception, TLGen_Bool::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, dark);
        flags = setFlag(flags, FLAG_1, theme != null);
        flags = setFlag(flags, FLAG_2, format != null);
        flags = setFlag(flags, FLAG_3, base_theme != null);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_1)) {
            theme.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_2)) {
            stream.writeString(format);
        }
        if (hasFlag(flags, FLAG_3)) {
            base_theme.serializeToStream(stream);
        }
    }
}
