// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_InputSavedStarGift extends TLObject {
    public static TLGen_InputSavedStarGift TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("InputSavedStarGift", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_InputSavedStarGift fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_InputSavedStarGift_inputSavedStarGiftChat.constructor:
                return new TLGen_InputSavedStarGift_inputSavedStarGiftChat();
            case TLGen_InputSavedStarGift_inputSavedStarGiftSlug.constructor:
                return new TLGen_InputSavedStarGift_inputSavedStarGiftSlug();
            case TLGen_InputSavedStarGift_inputSavedStarGiftUser.constructor:
                return new TLGen_InputSavedStarGift_inputSavedStarGiftUser();
        }
        return null;
    }
}
