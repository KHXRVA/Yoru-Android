// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_feed_getSponsoredMessages extends TLMethod<TLGen_messages_SponsoredMessages> {
    public static final int constructor = 0x87af16d4;

    private int flags;
    public boolean for_you;

    @Override
    public String getName() {
        return "feed.getSponsoredMessages";
    }

    @Override
    public TLGen_messages_SponsoredMessages deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_SponsoredMessages.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, for_you);
        stream.writeInt32(flags);
    }
}
