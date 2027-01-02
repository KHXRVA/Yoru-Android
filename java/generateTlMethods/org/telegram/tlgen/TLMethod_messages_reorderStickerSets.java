// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_messages_reorderStickerSets extends TLMethod<TLEnumObject<TLGen_Bool>> {
    public static final int constructor = 0x78337739;

    private int flags;
    public boolean masks;
    public boolean emojis;
    public ArrayList<Long> order = new ArrayList<>();

    @Override
    public String getName() {
        return "messages.reorderStickerSets";
    }

    @Override
    public TLEnumObject<TLGen_Bool> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLEnumObject.TLdeserialize(stream, constructor, exception, TLGen_Bool::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, masks);
        flags = setFlag(flags, FLAG_1, emojis);
        stream.writeInt32(flags);
        Vector.serializeLong(stream, order);
    }
}
