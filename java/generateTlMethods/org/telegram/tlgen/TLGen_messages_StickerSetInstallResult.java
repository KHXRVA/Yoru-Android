// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_messages_StickerSetInstallResult extends TLObject {
    public static TLGen_messages_StickerSetInstallResult TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("messages.StickerSetInstallResult", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_messages_StickerSetInstallResult fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_messages_StickerSetInstallResult_stickerSetInstallResultArchive.constructor:
                return new TLGen_messages_StickerSetInstallResult_stickerSetInstallResultArchive();
            case TLGen_messages_StickerSetInstallResult_stickerSetInstallResultSuccess.constructor:
                return new TLGen_messages_StickerSetInstallResult_stickerSetInstallResultSuccess();
        }
        return null;
    }
}
