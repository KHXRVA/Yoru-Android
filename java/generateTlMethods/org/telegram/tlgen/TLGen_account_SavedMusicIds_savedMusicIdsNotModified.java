// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_account_SavedMusicIds_savedMusicIdsNotModified extends TLGen_account_SavedMusicIds {
    public static final int constructor = 0x4fc81d6e;

    @Override
    public String getName() {
        return "account.savedMusicIdsNotModified";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
