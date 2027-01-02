// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_Update_updateFolderPeers extends TLGen_Update {
    public static final int constructor = 0x19360dc0;

    public ArrayList<TLGen_FolderPeer> folder_peers = new ArrayList<>();
    public int pts;
    public int pts_count;

    @Override
    public String getName() {
        return "updateFolderPeers";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        folder_peers = Vector.deserialize(stream, TLGen_FolderPeer::TLdeserialize, exception);
        pts = stream.readInt32(exception);
        pts_count = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        Vector.serialize(stream, folder_peers);
        stream.writeInt32(pts);
        stream.writeInt32(pts_count);
    }
}
