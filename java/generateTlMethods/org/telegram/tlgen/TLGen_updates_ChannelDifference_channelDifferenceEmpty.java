// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_updates_ChannelDifference_channelDifferenceEmpty extends TLGen_updates_ChannelDifference {
    public static final int constructor = 0x3e11affb;

    @Override
    public String getName() {
        return "updates.channelDifferenceEmpty";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        isFinal = hasFlag(flags, FLAG_0);
        pts = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_1)) {
            timeout = stream.readInt32(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, isFinal);
        stream.writeInt32(flags);
        stream.writeInt32(pts);
        if (hasFlag(flags, FLAG_1)) {
            stream.writeInt32(timeout);
        }
    }
}
