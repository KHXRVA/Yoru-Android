// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_contacts_search extends TLMethod<TLGen_contacts_Found> {
    public static final int constructor = 0x5f58d0f;

    private int flags;
    public boolean broadcasts;
    public boolean bots;
    public String q;
    public int limit;

    @Override
    public String getName() {
        return "contacts.search";
    }

    @Override
    public TLGen_contacts_Found deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_contacts_Found.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, broadcasts);
        flags = setFlag(flags, FLAG_1, bots);
        stream.writeInt32(flags);
        stream.writeString(q);
        stream.writeInt32(limit);
    }
}
