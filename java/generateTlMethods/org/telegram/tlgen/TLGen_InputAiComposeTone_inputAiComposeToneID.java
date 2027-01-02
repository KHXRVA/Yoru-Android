// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_InputAiComposeTone_inputAiComposeToneID extends TLGen_InputAiComposeTone {
    public static final int constructor = 0x773c080;

    public long id;
    public long access_hash;

    @Override
    public String getName() {
        return "inputAiComposeToneID";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        id = stream.readInt64(exception);
        access_hash = stream.readInt64(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(id);
        stream.writeInt64(access_hash);
    }
}
