// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_fragment_getCollectibleInfo extends TLMethod<TLGen_fragment_CollectibleInfo> {
    public static final int constructor = 0xbe1e85ba;

    public TLGen_InputCollectible collectible;

    @Override
    public String getName() {
        return "fragment.getCollectibleInfo";
    }

    @Override
    public TLGen_fragment_CollectibleInfo deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_fragment_CollectibleInfo.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        collectible.serializeToStream(stream);
    }
}
