// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_premium_getBoostsList extends TLMethod<TLGen_premium_BoostsList> {
    public static final int constructor = 0x60f67660;

    private int flags;
    public boolean gifts;
    public TLGen_InputPeer peer;
    public String offset;
    public int limit;

    @Override
    public String getName() {
        return "premium.getBoostsList";
    }

    @Override
    public TLGen_premium_BoostsList deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_premium_BoostsList.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, gifts);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
        stream.writeString(offset);
        stream.writeInt32(limit);
    }
}
