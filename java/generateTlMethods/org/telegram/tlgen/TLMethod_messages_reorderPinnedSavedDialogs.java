// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_messages_reorderPinnedSavedDialogs extends TLMethod<TLEnumObject<TLGen_Bool>> {
    public static final int constructor = 0x8b716587;

    private int flags;
    public boolean force;
    public ArrayList<TLGen_InputDialogPeer> order = new ArrayList<>();

    @Override
    public String getName() {
        return "messages.reorderPinnedSavedDialogs";
    }

    @Override
    public TLEnumObject<TLGen_Bool> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLEnumObject.TLdeserialize(stream, constructor, exception, TLGen_Bool::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, force);
        stream.writeInt32(flags);
        Vector.serialize(stream, order);
    }
}
