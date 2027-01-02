// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_help_getRecentMeUrls extends TLMethod<TLGen_help_RecentMeUrls> {
    public static final int constructor = 0x3dc0f114;

    public String referer;

    @Override
    public String getName() {
        return "help.getRecentMeUrls";
    }

    @Override
    public TLGen_help_RecentMeUrls deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_help_RecentMeUrls.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(referer);
    }
}
