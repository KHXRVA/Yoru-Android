// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_PhoneCall_phoneCallDiscarded extends TLGen_PhoneCall {
    public static final int constructor = 0x50ca4de1;

    private int flags;
    public int duration;

    @Override
    public String getName() {
        return "phoneCallDiscarded";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        need_rating = hasFlag(flags, FLAG_2);
        need_debug = hasFlag(flags, FLAG_3);
        video = hasFlag(flags, FLAG_6);
        id = stream.readInt64(exception);
        if (hasFlag(flags, FLAG_0)) {
            reason = TLGen_PhoneCallDiscardReason.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_1)) {
            duration = stream.readInt32(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_2, need_rating);
        flags = setFlag(flags, FLAG_3, need_debug);
        flags = setFlag(flags, FLAG_6, video);
        stream.writeInt32(flags);
        stream.writeInt64(id);
        if (hasFlag(flags, FLAG_0)) {
            reason.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_1)) {
            stream.writeInt32(duration);
        }
    }
}
