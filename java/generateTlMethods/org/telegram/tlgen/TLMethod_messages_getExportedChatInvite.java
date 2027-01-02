// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_getExportedChatInvite extends TLMethod<TLGen_messages_ExportedChatInvite> {
    public static final int constructor = 0x73746f5c;

    public TLGen_InputPeer peer;
    public String link;

    @Override
    public String getName() {
        return "messages.getExportedChatInvite";
    }

    @Override
    public TLGen_messages_ExportedChatInvite deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_ExportedChatInvite.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
        stream.writeString(link);
    }
}
