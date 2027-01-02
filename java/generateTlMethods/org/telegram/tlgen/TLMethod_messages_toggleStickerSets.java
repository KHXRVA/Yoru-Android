// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_messages_toggleStickerSets extends TLMethod<TLEnumObject<TLGen_Bool>> {
    public static final int constructor = 0xb5052fea;

    private int flags;
    public boolean uninstall;
    public boolean archive;
    public boolean unarchive;
    public ArrayList<TLGen_InputStickerSet> stickersets = new ArrayList<>();

    @Override
    public String getName() {
        return "messages.toggleStickerSets";
    }

    @Override
    public TLEnumObject<TLGen_Bool> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLEnumObject.TLdeserialize(stream, constructor, exception, TLGen_Bool::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, uninstall);
        flags = setFlag(flags, FLAG_1, archive);
        flags = setFlag(flags, FLAG_2, unarchive);
        stream.writeInt32(flags);
        Vector.serialize(stream, stickersets);
    }
}
