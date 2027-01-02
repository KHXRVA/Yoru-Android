// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_InputFileLocation_inputFileLocation extends TLGen_InputFileLocation {
    public static final int constructor = 0xdfdaabe1;

    @Override
    public String getName() {
        return "inputFileLocation";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        volume_id = stream.readInt64(exception);
        local_id = stream.readInt32(exception);
        secret = stream.readInt64(exception);
        file_reference = stream.readByteArray(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(volume_id);
        stream.writeInt32(local_id);
        stream.writeInt64(secret);
        stream.writeByteArray(file_reference);
    }
}
