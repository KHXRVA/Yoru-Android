// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_messages_StickerSetInstallResult_stickerSetInstallResultSuccess extends TLGen_messages_StickerSetInstallResult {
    public static final int constructor = 0x38641628;

    @Override
    public String getName() {
        return "messages.stickerSetInstallResultSuccess";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
