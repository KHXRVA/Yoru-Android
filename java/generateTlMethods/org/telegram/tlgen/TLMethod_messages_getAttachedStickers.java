// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

public final class TLMethod_messages_getAttachedStickers extends TLMethod<Vector<TLGen_StickerSetCovered>> {
    public static final int constructor = 0xcc5b67cc;

    public TLGen_InputStickeredMedia media;

    @Override
    public String getName() {
        return "messages.getAttachedStickers";
    }

    @Override
    public Vector<TLGen_StickerSetCovered> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return Vector.TLDeserialize(stream, constructor, exception, TLGen_StickerSetCovered::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        media.serializeToStream(stream);
    }
}
