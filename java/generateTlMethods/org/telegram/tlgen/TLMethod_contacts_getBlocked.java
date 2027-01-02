// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_contacts_getBlocked extends TLMethod<TLGen_contacts_Blocked> {
    public static final int constructor = 0x9a868f80;

    private int flags;
    public boolean my_stories_from;
    public int offset;
    public int limit;

    @Override
    public String getName() {
        return "contacts.getBlocked";
    }

    @Override
    public TLGen_contacts_Blocked deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_contacts_Blocked.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, my_stories_from);
        stream.writeInt32(flags);
        stream.writeInt32(offset);
        stream.writeInt32(limit);
    }
}
