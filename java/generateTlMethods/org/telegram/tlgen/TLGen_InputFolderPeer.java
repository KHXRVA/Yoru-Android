// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_InputFolderPeer extends TLObject {
    public static final int constructor = 0xfbd2c296;

    public TLGen_InputPeer peer;
    public int folder_id;

    public static TLGen_InputFolderPeer TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_InputFolderPeer result = TLGen_InputFolderPeer.constructor != constructor ? null : new TLGen_InputFolderPeer();
        return TLdeserialize("inputFolderPeer", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "inputFolderPeer";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        peer = TLGen_InputPeer.TLdeserialize(stream, stream.readInt32(exception), exception);
        folder_id = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
        stream.writeInt32(folder_id);
    }
}
