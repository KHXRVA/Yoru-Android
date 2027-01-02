// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_InputChatlist extends TLObject {
    public static final int constructor = 0xf3e0da33;

    public int filter_id;

    public static TLGen_InputChatlist TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_InputChatlist result = TLGen_InputChatlist.constructor != constructor ? null : new TLGen_InputChatlist();
        return TLdeserialize("inputChatlistDialogFilter", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "inputChatlistDialogFilter";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        filter_id = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(filter_id);
    }
}
