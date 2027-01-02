// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_messages_FoundStickerSets extends TLObject {
    public static TLGen_messages_FoundStickerSets TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("messages.FoundStickerSets", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_messages_FoundStickerSets fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_messages_FoundStickerSets_foundStickerSets.constructor:
                return new TLGen_messages_FoundStickerSets_foundStickerSets();
            case TLGen_messages_FoundStickerSets_foundStickerSetsNotModified.constructor:
                return new TLGen_messages_FoundStickerSets_foundStickerSetsNotModified();
        }
        return null;
    }
}
