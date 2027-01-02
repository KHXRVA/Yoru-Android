// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updateJoinChatWebViewDecision extends TLGen_Update {
    public static final int constructor = 0xbdac7e70;

    public TLGen_Peer peer;
    public long query_id;
    public TLGen_JoinChatBotResult result;

    @Override
    public String getName() {
        return "updateJoinChatWebViewDecision";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        peer = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
        query_id = stream.readInt64(exception);
        result = TLGen_JoinChatBotResult.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
        stream.writeInt64(query_id);
        result.serializeToStream(stream);
    }
}
