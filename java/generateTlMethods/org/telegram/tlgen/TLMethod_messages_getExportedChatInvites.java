// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_getExportedChatInvites extends TLMethod<TLGen_messages_ExportedChatInvites> {
    public static final int constructor = 0xa2b5a3f6;

    public int flags;
    public boolean revoked;
    public TLGen_InputPeer peer;
    public TLGen_InputUser admin_id;
    public int offset_date;
    public String offset_link;
    public int limit;

    @Override
    public String getName() {
        return "messages.getExportedChatInvites";
    }

    @Override
    public TLGen_messages_ExportedChatInvites deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_ExportedChatInvites.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_3, revoked);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
        admin_id.serializeToStream(stream);
        if (hasFlag(flags, FLAG_2)) {
            stream.writeInt32(offset_date);
            stream.writeString(offset_link);
        }
        stream.writeInt32(limit);
    }
}
