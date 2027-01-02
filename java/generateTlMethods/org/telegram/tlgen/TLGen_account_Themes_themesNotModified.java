// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_account_Themes_themesNotModified extends TLGen_account_Themes {
    public static final int constructor = 0xf41eb622;

    @Override
    public String getName() {
        return "account.themesNotModified";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
