// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_ShareThemeBackdrops_shareThemeBackdropsNotModified extends TLGen_ShareThemeBackdrops {
    public static final int constructor = 0x7a3f6dff;

    @Override
    public String getName() {
        return "shareThemeBackdropsNotModified";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
