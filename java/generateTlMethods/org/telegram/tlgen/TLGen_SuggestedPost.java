// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;

public final class TLGen_SuggestedPost extends TLObject {
    public static final int constructor = 0xe8e37e5;

    public int flags;
    public boolean accepted;
    public boolean rejected;
    public TL_stars.StarsAmount price;
    public int schedule_date;

    public static TLGen_SuggestedPost TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_SuggestedPost result = TLGen_SuggestedPost.constructor != constructor ? null : new TLGen_SuggestedPost();
        return TLdeserialize("suggestedPost", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "suggestedPost";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        accepted = hasFlag(flags, FLAG_1);
        rejected = hasFlag(flags, FLAG_2);
        if (hasFlag(flags, FLAG_3)) {
            price = TL_stars.StarsAmount.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_0)) {
            schedule_date = stream.readInt32(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_1, accepted);
        flags = setFlag(flags, FLAG_2, rejected);
        flags = setFlag(flags, FLAG_3, price != null);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_3)) {
            price.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt32(schedule_date);
        }
    }
}
