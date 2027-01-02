// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_SendMessageAction_sendMessageStopDraftAction extends TLGen_SendMessageAction {
    public static final int constructor = 0xfbf902b0;

    public long random_id;

    @Override
    public String getName() {
        return "sendMessageStopDraftAction";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        random_id = stream.readInt64(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(random_id);
    }
}
