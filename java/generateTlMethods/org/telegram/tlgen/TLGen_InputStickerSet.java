// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

public abstract class TLGen_InputStickerSet extends TLObject {
    public long id;
    public long access_hash;
    public String short_name;

    public static TLGen_InputStickerSet TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("InputStickerSet", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_InputStickerSet fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_InputStickerSet_inputStickerSetAnimatedEmoji.constructor:
                return new TLGen_InputStickerSet_inputStickerSetAnimatedEmoji();
            case TLGen_InputStickerSet_inputStickerSetDice.constructor:
                return new TLGen_InputStickerSet_inputStickerSetDice();
            case TLRPC.TL_inputStickerSetDice_layer111.constructor:
                return new TLRPC.TL_inputStickerSetDice_layer111();
            case TLGen_InputStickerSet_inputStickerSetEmojiChannelDefaultStatuses.constructor:
                return new TLGen_InputStickerSet_inputStickerSetEmojiChannelDefaultStatuses();
            case TLGen_InputStickerSet_inputStickerSetEmojiDefaultStatuses.constructor:
                return new TLGen_InputStickerSet_inputStickerSetEmojiDefaultStatuses();
            case TLGen_InputStickerSet_inputStickerSetEmojiDefaultTopicIcons.constructor:
                return new TLGen_InputStickerSet_inputStickerSetEmojiDefaultTopicIcons();
            case TLGen_InputStickerSet_inputStickerSetEmojiGenericAnimations.constructor:
                return new TLGen_InputStickerSet_inputStickerSetEmojiGenericAnimations();
            case TLGen_InputStickerSet_inputStickerSetEmpty.constructor:
                return new TLGen_InputStickerSet_inputStickerSetEmpty();
            case TLGen_InputStickerSet_inputStickerSetID.constructor:
                return new TLGen_InputStickerSet_inputStickerSetID();
            case TLGen_InputStickerSet_inputStickerSetPremiumGifts.constructor:
                return new TLGen_InputStickerSet_inputStickerSetPremiumGifts();
            case TLGen_InputStickerSet_inputStickerSetShortName.constructor:
                return new TLGen_InputStickerSet_inputStickerSetShortName();
            case TLGen_InputStickerSet_inputStickerSetTonGifts.constructor:
                return new TLGen_InputStickerSet_inputStickerSetTonGifts();
        }
        return null;
    }
}
