// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public class TLGen_SendMessageAction_sendMessageUploadAudioAction extends TLGen_SendMessageAction {
    public static final int constructor = 0xf351d7ab;

    public int progress;

    @Override
    public String getName() {
        return "sendMessageUploadAudioAction";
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
