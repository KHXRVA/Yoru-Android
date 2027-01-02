// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_account_WallPapers_wallPapersNotModified extends TLGen_account_WallPapers {
    public static final int constructor = 0x1c199183;

    @Override
    public String getName() {
        return "account.wallPapersNotModified";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
