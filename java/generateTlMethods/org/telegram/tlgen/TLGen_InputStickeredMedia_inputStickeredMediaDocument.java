// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_InputStickeredMedia_inputStickeredMediaDocument extends TLGen_InputStickeredMedia {
    public static final int constructor = 0x438865b;

    public TLGen_InputDocument id;

    @Override
    public String getName() {
        return "inputStickeredMediaDocument";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        id = TLGen_InputDocument.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        id.serializeToStream(stream);
    }
}
