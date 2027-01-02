// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public class TLGen_ExportedNoPaidMessagesToken_exportedNoPaidMessagesToken extends TLGen_ExportedNoPaidMessagesToken {
    public static final int constructor = 0x695dd042;

    @Override
    public String getName() {
        return "exportedNoPaidMessagesToken";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        token = stream.readString(exception);
        url = stream.readString(exception);
        if (hasFlag(flags, FLAG_0)) {
            expires = stream.readInt32(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        stream.writeString(token);
        stream.writeString(url);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt32(expires);
        }
    }
}
