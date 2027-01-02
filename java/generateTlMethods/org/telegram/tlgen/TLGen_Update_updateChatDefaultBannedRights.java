// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;

public final class TLGen_Update_updateChatDefaultBannedRights extends TLGen_Update {
    public static final int constructor = 0x54c01850;

    public TLGen_Peer peer;
    public TLRPC.TL_chatBannedRights default_banned_rights;
    public int version;

    @Override
    public String getName() {
        return "updateChatDefaultBannedRights";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        peer = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
        default_banned_rights = TLRPC.TL_chatBannedRights.TLdeserialize(stream, stream.readInt32(exception), exception);
        version = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
        default_banned_rights.serializeToStream(stream);
        stream.writeInt32(version);
    }
}
