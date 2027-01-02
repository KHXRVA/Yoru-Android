// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updatePeerWallpaper extends TLGen_Update {
    public static final int constructor = 0xae3f101d;

    private int flags;
    public boolean wallpaper_overridden;
    public TLGen_Peer peer;
    public TLGen_WallPaper wallpaper;

    @Override
    public String getName() {
        return "updatePeerWallpaper";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        wallpaper_overridden = hasFlag(flags, FLAG_1);
        peer = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
        if (hasFlag(flags, FLAG_0)) {
            wallpaper = TLGen_WallPaper.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_1, wallpaper_overridden);
        flags = setFlag(flags, FLAG_0, wallpaper != null);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
        if (hasFlag(flags, FLAG_0)) {
            wallpaper.serializeToStream(stream);
        }
    }
}
