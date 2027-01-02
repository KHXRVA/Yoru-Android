// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_StoriesStealthMode extends TLObject {
    public static final int constructor = 0x712e27fd;

    public int flags;
    public int active_until_date;
    public int cooldown_until_date;

    public static TLGen_StoriesStealthMode TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_StoriesStealthMode result = TLGen_StoriesStealthMode.constructor != constructor ? null : new TLGen_StoriesStealthMode();
        return TLdeserialize("storiesStealthMode", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "storiesStealthMode";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_0)) {
            active_until_date = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_1)) {
            cooldown_until_date = stream.readInt32(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt32(active_until_date);
        }
        if (hasFlag(flags, FLAG_1)) {
            stream.writeInt32(cooldown_until_date);
        }
    }
}
