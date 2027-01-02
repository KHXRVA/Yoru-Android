// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_account_ChatThemes_chatThemesNotModified extends TLGen_account_ChatThemes {
    public static final int constructor = 0xe011e1c4;

    @Override
    public String getName() {
        return "account.chatThemesNotModified";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
