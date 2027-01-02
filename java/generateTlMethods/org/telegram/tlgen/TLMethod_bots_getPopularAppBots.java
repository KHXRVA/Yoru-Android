// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_bots_getPopularAppBots extends TLMethod<TLGen_bots_PopularAppBots> {
    public static final int constructor = 0xc2510192;

    public String offset;
    public int limit;

    @Override
    public String getName() {
        return "bots.getPopularAppBots";
    }

    @Override
    public TLGen_bots_PopularAppBots deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_bots_PopularAppBots.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(offset);
        stream.writeInt32(limit);
    }
}
