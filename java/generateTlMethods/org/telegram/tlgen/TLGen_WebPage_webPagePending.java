// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public class TLGen_WebPage_webPagePending extends TLGen_WebPage {
    public static final int constructor = 0xb0d13e47;

    @Override
    public String getName() {
        return "webPagePending";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        id = stream.readInt64(exception);
        if (hasFlag(flags, FLAG_0)) {
            url = stream.readString(exception);
        }
        date = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        stream.writeInt64(id);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(url);
        }
        stream.writeInt32(date);
    }
}
