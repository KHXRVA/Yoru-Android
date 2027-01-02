// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_feed_HiddenChannel extends TLObject {
    public static final int constructor = 0xb1e5b0c4;

    public TLGen_Peer peer;
    public int hidden_at;

    public static TLGen_feed_HiddenChannel TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_feed_HiddenChannel result = TLGen_feed_HiddenChannel.constructor != constructor ? null : new TLGen_feed_HiddenChannel();
        return TLdeserialize("feed.hiddenChannel", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "feed.hiddenChannel";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        peer = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
        hidden_at = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
        stream.writeInt32(hidden_at);
    }
}
