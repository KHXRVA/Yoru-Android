// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_account_updateTheme extends TLMethod<TLRPC.TL_theme> {
    public static final int constructor = 0x2bf40ccc;

    private int flags;
    public String format;
    public TLGen_InputTheme theme;
    public String slug;
    public String title;
    public TLGen_InputDocument document;
    public ArrayList<TLGen_InputThemeSettings> settings;

    @Override
    public String getName() {
        return "account.updateTheme";
    }

    @Override
    public TLRPC.TL_theme deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLRPC.TL_theme.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, slug != null);
        flags = setFlag(flags, FLAG_1, title != null);
        flags = setFlag(flags, FLAG_2, document != null);
        flags = setFlag(flags, FLAG_3, settings != null);
        stream.writeInt32(flags);
        stream.writeString(format);
        theme.serializeToStream(stream);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(slug);
        }
        if (hasFlag(flags, FLAG_1)) {
            stream.writeString(title);
        }
        if (hasFlag(flags, FLAG_2)) {
            document.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_3)) {
            Vector.serialize(stream, settings);
        }
    }
}
