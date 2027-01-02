// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_stories_getAlbums extends TLMethod<TLGen_stories_Albums> {
    public static final int constructor = 0x25b3eac7;

    public TLGen_InputPeer peer;
    public long hash;

    @Override
    public String getName() {
        return "stories.getAlbums";
    }

    @Override
    public TLGen_stories_Albums deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_stories_Albums.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
        stream.writeInt64(hash);
    }
}
