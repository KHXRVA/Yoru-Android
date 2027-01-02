// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_contacts_setBlocked extends TLMethod<TLEnumObject<TLGen_Bool>> {
    public static final int constructor = 0x94c65c76;

    private int flags;
    public boolean my_stories_from;
    public ArrayList<TLGen_InputPeer> id = new ArrayList<>();
    public int limit;

    @Override
    public String getName() {
        return "contacts.setBlocked";
    }

    @Override
    public TLEnumObject<TLGen_Bool> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLEnumObject.TLdeserialize(stream, constructor, exception, TLGen_Bool::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, my_stories_from);
        stream.writeInt32(flags);
        Vector.serialize(stream, id);
        stream.writeInt32(limit);
    }
}
