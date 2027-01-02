// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_RecentMeUrl_recentMeUrlUser extends TLGen_RecentMeUrl {
    public static final int constructor = 0xb92c09e2;

    @Override
    public String getName() {
        return "recentMeUrlUser";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        url = stream.readString(exception);
        user_id = stream.readInt64(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(url);
        stream.writeInt64(user_id);
    }
}
