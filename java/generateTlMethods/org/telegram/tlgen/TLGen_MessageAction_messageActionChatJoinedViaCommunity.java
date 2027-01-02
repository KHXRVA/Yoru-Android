// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_MessageAction_messageActionChatJoinedViaCommunity extends TLGen_MessageAction {
    public static final int constructor = 0x4a8bfe80;

    public long community_id;

    @Override
    public String getName() {
        return "messageActionChatJoinedViaCommunity";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        community_id = stream.readInt64(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(community_id);
    }
}
