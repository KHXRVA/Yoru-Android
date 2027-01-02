// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Chat_communityForbidden extends TLGen_Chat {
    public static final int constructor = 0xfd3cdab8;

    @Override
    public String getName() {
        return "communityForbidden";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        id = stream.readInt64(exception);
        if (hasFlag(flags, FLAG_13)) {
            access_hash = stream.readInt64(exception);
        }
        title = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        stream.writeInt64(id);
        if (hasFlag(flags, FLAG_13)) {
            stream.writeInt64(access_hash);
        }
        stream.writeString(title);
    }
}
