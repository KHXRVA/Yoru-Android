// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_premium_getUserBoosts extends TLMethod<TLGen_premium_BoostsList> {
    public static final int constructor = 0x39854d1f;

    public TLGen_InputPeer peer;
    public TLGen_InputUser user_id;

    @Override
    public String getName() {
        return "premium.getUserBoosts";
    }

    @Override
    public TLGen_premium_BoostsList deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_premium_BoostsList.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
        user_id.serializeToStream(stream);
    }
}
