// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_premium_applyBoost extends TLMethod<TLGen_premium_MyBoosts> {
    public static final int constructor = 0x6b7da746;

    public int flags;
    public ArrayList<Integer> slots = new ArrayList<>();
    public TLGen_InputPeer peer;

    @Override
    public String getName() {
        return "premium.applyBoost";
    }

    @Override
    public TLGen_premium_MyBoosts deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_premium_MyBoosts.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_0)) {
            Vector.serializeInt(stream, slots);
        }
        peer.serializeToStream(stream);
    }
}
