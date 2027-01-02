// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_InputWebFileLocation_inputWebFileLocation extends TLGen_InputWebFileLocation {
    public static final int constructor = 0xc239d686;

    public String url;
    public long access_hash;

    @Override
    public String getName() {
        return "inputWebFileLocation";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        url = stream.readString(exception);
        access_hash = stream.readInt64(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(url);
        stream.writeInt64(access_hash);
    }
}
