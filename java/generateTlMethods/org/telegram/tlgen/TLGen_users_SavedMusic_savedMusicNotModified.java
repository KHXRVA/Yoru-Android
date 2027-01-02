// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_users_SavedMusic_savedMusicNotModified extends TLGen_users_SavedMusic {
    public static final int constructor = 0xe3878aa4;

    public int count;

    @Override
    public String getName() {
        return "users.savedMusicNotModified";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        count = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(count);
    }
}
