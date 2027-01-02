// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;

public final class TLGen_MediaArea_mediaAreaSuggestedReaction extends TLGen_MediaArea {
    public static final int constructor = 0x14455871;

    private int flags;

    @Override
    public String getName() {
        return "mediaAreaSuggestedReaction";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        dark = hasFlag(flags, FLAG_0);
        flipped = hasFlag(flags, FLAG_1);
        coordinates = TLGen_MediaAreaCoordinates.TLdeserialize(stream, stream.readInt32(exception), exception);
        reaction = TLRPC.Reaction.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, dark);
        flags = setFlag(flags, FLAG_1, flipped);
        stream.writeInt32(flags);
        coordinates.serializeToStream(stream);
        reaction.serializeToStream(stream);
    }
}
