// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_updates_getDifference extends TLMethod<TLGen_updates_Difference> {
    public static final int constructor = 0x19c2f763;

    public int flags;
    public int pts;
    public int pts_limit;
    public int pts_total_limit;
    public int date;
    public int qts;
    public int qts_limit;

    @Override
    public String getName() {
        return "updates.getDifference";
    }

    @Override
    public TLGen_updates_Difference deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_updates_Difference.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        stream.writeInt32(pts);
        if (hasFlag(flags, FLAG_1)) {
            stream.writeInt32(pts_limit);
        }
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt32(pts_total_limit);
        }
        stream.writeInt32(date);
        stream.writeInt32(qts);
        if (hasFlag(flags, FLAG_2)) {
            stream.writeInt32(qts_limit);
        }
    }
}
