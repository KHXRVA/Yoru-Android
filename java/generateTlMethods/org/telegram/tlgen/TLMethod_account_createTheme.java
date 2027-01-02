// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_account_createTheme extends TLMethod<TLRPC.TL_theme> {
    public static final int constructor = 0x652e4400;

    private int flags;
    public String slug;
    public String title;
    public TLGen_InputDocument document;
    public ArrayList<TLGen_InputThemeSettings> settings;

    @Override
    public String getName() {
        return "account.createTheme";
    }

    @Override
    public TLRPC.TL_theme deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLRPC.TL_theme.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_2, document != null);
        flags = setFlag(flags, FLAG_3, settings != null);
        stream.writeInt32(flags);
        stream.writeString(slug);
        stream.writeString(title);
        if (hasFlag(flags, FLAG_2)) {
            document.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_3)) {
            Vector.serialize(stream, settings);
        }
    }
}
