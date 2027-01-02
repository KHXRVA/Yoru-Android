// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public class TLGen_MessageAction_messageActionChatJoinedByLink extends TLGen_MessageAction {
    public static final int constructor = 0x31224c3;

    public long inviter_id;

    @Override
    public String getName() {
        return "messageActionChatJoinedByLink";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        inviter_id = stream.readInt64(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(inviter_id);
    }
}
