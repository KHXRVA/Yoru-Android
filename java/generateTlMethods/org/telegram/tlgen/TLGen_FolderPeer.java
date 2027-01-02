// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_FolderPeer extends TLObject {
    public static final int constructor = 0xe9baa668;

    public TLGen_Peer peer;
    public int folder_id;

    public static TLGen_FolderPeer TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_FolderPeer result = TLGen_FolderPeer.constructor != constructor ? null : new TLGen_FolderPeer();
        return TLdeserialize("folderPeer", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "folderPeer";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        peer = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
        folder_id = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
        stream.writeInt32(folder_id);
    }
}
