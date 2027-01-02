// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_SponsoredPeer extends TLObject {
    public static final int constructor = 0xc69708d3;

    private int flags;
    public byte[] random_id;
    public TLGen_Peer peer;
    public String sponsor_info;
    public String additional_info;

    public static TLGen_SponsoredPeer TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_SponsoredPeer result = TLGen_SponsoredPeer.constructor != constructor ? null : new TLGen_SponsoredPeer();
        return TLdeserialize("sponsoredPeer", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "sponsoredPeer";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        random_id = stream.readByteArray(exception);
        peer = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
        if (hasFlag(flags, FLAG_0)) {
            sponsor_info = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_1)) {
            additional_info = stream.readString(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        stream.writeByteArray(random_id);
        peer.serializeToStream(stream);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(sponsor_info);
        }
        if (hasFlag(flags, FLAG_1)) {
            stream.writeString(additional_info);
        }
    }
}
