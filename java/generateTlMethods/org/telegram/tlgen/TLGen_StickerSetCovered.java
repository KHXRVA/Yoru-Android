// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

import java.util.ArrayList;

public abstract class TLGen_StickerSetCovered extends TLObject {
    public TLRPC.StickerSet set;
    public ArrayList<TLRPC.Document> covers = new ArrayList<>();
    public TLRPC.Document cover;

    public static TLGen_StickerSetCovered TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("StickerSetCovered", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_StickerSetCovered fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_StickerSetCovered_stickerSetCovered.constructor:
                return new TLGen_StickerSetCovered_stickerSetCovered();
            case TLGen_StickerSetCovered_stickerSetFullCovered.constructor:
                return new TLGen_StickerSetCovered_stickerSetFullCovered();
            case TLRPC.TL_stickerSetFullCovered_layer146.constructor:
                return new TLRPC.TL_stickerSetFullCovered_layer146();
            case TLGen_StickerSetCovered_stickerSetMultiCovered.constructor:
                return new TLGen_StickerSetCovered_stickerSetMultiCovered();
            case TLGen_StickerSetCovered_stickerSetNoCovered.constructor:
                return new TLGen_StickerSetCovered_stickerSetNoCovered();
        }
        return null;
    }
}
