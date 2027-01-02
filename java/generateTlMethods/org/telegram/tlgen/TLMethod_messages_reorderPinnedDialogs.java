// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_messages_reorderPinnedDialogs extends TLMethod<TLEnumObject<TLGen_Bool>> {
    public static final int constructor = 0x3b1adf37;

    private int flags;
    public boolean force;
    public int folder_id;
    public ArrayList<TLGen_InputDialogPeer> order = new ArrayList<>();

    @Override
    public String getName() {
        return "messages.reorderPinnedDialogs";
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
        stream.writeInt32(folder_id);
        Vector.serialize(stream, order);
    }
}
