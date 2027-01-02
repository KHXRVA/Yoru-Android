// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_contacts_block extends TLMethod<TLEnumObject<TLGen_Bool>> {
    public static final int constructor = 0x74cf44fe;

    private int flags;
    public boolean my_stories_from;
    public int until_date;
    public TLGen_InputPeer id;

    @Override
    public String getName() {
        return "contacts.block";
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
        if (hasFlag(flags, FLAG_1)) {
            stream.writeInt32(until_date);
        }
        id.serializeToStream(stream);
    }
}
