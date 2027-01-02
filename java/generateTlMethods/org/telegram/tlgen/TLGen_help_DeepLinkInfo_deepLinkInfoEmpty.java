// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_help_DeepLinkInfo_deepLinkInfoEmpty extends TLGen_help_DeepLinkInfo {
    public static final int constructor = 0x66afa166;

    @Override
    public String getName() {
        return "help.deepLinkInfoEmpty";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
