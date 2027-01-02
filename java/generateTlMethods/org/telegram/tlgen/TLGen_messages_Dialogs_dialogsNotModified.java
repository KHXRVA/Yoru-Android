// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_messages_Dialogs_dialogsNotModified extends TLGen_messages_Dialogs {
    public static final int constructor = 0xf0e3e596;

    @Override
    public String getName() {
        return "messages.dialogsNotModified";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        count = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(count);
    }
}
