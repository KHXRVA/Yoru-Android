// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public class TLGen_SendMessageAction_sendMessageUploadDocumentAction extends TLGen_SendMessageAction {
    public static final int constructor = 0xaa0cd9e4;

    public int progress;

    @Override
    public String getName() {
        return "sendMessageUploadDocumentAction";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        progress = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(progress);
    }
}
