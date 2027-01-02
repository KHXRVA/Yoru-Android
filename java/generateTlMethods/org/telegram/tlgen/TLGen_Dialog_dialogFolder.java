// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Dialog_dialogFolder extends TLGen_Dialog {
    public static final int constructor = 0x71bd134c;

    public TLGen_Folder folder;
    public int unread_muted_peers_count;
    public int unread_unmuted_peers_count;
    public int unread_muted_messages_count;
    public int unread_unmuted_messages_count;

    {
        isFolder = true;
    }

    @Override
    public String getName() {
        return "dialogFolder";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        pinned = hasFlag(flags, FLAG_2);
        folder = TLGen_Folder.TLdeserialize(stream, stream.readInt32(exception), exception);
        peer = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
        top_message = stream.readInt32(exception);
        unread_muted_peers_count = stream.readInt32(exception);
        unread_unmuted_peers_count = stream.readInt32(exception);
        unread_muted_messages_count = stream.readInt32(exception);
        unread_unmuted_messages_count = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_2, pinned);
        stream.writeInt32(flags);
        folder.serializeToStream(stream);
        peer.serializeToStream(stream);
        stream.writeInt32(top_message);
        stream.writeInt32(unread_muted_peers_count);
        stream.writeInt32(unread_unmuted_peers_count);
        stream.writeInt32(unread_muted_messages_count);
        stream.writeInt32(unread_unmuted_messages_count);
    }
}
