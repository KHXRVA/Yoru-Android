// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_RecentMeUrl_recentMeUrlUnknown extends TLGen_RecentMeUrl {
    public static final int constructor = 0x46e1d13d;

    @Override
    public String getName() {
        return "recentMeUrlUnknown";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        url = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(url);
    }
}
