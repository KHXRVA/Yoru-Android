// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;

public final class TLMethod_messages_editChatDefaultBannedRights extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0xa5866b41;

    public TLGen_InputPeer peer;
    public TLRPC.TL_chatBannedRights banned_rights;

    @Override
    public String getName() {
        return "messages.editChatDefaultBannedRights";
    }

    @Override
    public TLGen_Updates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Updates.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
        banned_rights.serializeToStream(stream);
    }
}
