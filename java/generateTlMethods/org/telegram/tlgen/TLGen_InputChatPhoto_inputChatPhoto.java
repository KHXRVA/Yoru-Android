// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_InputChatPhoto_inputChatPhoto extends TLGen_InputChatPhoto {
    public static final int constructor = 0x8953ad37;

    public TLGen_InputPhoto id;

    @Override
    public String getName() {
        return "inputChatPhoto";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        id = TLGen_InputPhoto.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        id.serializeToStream(stream);
    }
}
