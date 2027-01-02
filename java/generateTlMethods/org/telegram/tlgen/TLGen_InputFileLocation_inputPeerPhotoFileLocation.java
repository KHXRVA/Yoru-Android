// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_InputFileLocation_inputPeerPhotoFileLocation extends TLGen_InputFileLocation {
    public static final int constructor = 0x37257e99;

    private int flags;
    public boolean big;
    public TLGen_InputPeer peer;
    public long photo_id;

    @Override
    public String getName() {
        return "inputPeerPhotoFileLocation";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        big = hasFlag(flags, FLAG_0);
        peer = TLGen_InputPeer.TLdeserialize(stream, stream.readInt32(exception), exception);
        photo_id = stream.readInt64(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, big);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
        stream.writeInt64(photo_id);
    }
}
