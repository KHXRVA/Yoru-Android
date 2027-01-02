// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_ShareTheme_shareThemeDefault extends TLGen_ShareTheme {
    public static final int constructor = 0x95ace84f;

    @Override
    public String getName() {
        return "shareThemeDefault";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
