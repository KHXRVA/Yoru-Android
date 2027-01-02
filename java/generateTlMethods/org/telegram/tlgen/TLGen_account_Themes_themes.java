// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_account_Themes_themes extends TLGen_account_Themes {
    public static final int constructor = 0x9a3d8c6d;

    public long hash;
    public ArrayList<TLRPC.TL_theme> themes = new ArrayList<>();

    @Override
    public String getName() {
        return "account.themes";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        hash = stream.readInt64(exception);
        themes = Vector.deserialize(stream, TLRPC.TL_theme::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(hash);
        Vector.serialize(stream, themes);
    }
}
