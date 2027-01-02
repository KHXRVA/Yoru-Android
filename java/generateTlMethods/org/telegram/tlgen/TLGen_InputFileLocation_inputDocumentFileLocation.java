// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_InputFileLocation_inputDocumentFileLocation extends TLGen_InputFileLocation {
    public static final int constructor = 0xbad07584;

    @Override
    public String getName() {
        return "inputDocumentFileLocation";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        id = stream.readInt64(exception);
        access_hash = stream.readInt64(exception);
        file_reference = stream.readByteArray(exception);
        thumb_size = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(id);
        stream.writeInt64(access_hash);
        stream.writeByteArray(file_reference);
        stream.writeString(thumb_size);
    }
}
