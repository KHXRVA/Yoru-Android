// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_MessageViews extends TLObject {
    public static final int constructor = 0x455b853d;

    public int flags;
    public int views;
    public int forwards;
    public TLGen_MessageReplies replies;

    public static TLGen_MessageViews TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_MessageViews result = TLGen_MessageViews.constructor != constructor ? null : new TLGen_MessageViews();
        return TLdeserialize("messageViews", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "messageViews";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_0)) {
            views = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_1)) {
            forwards = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_2)) {
            replies = TLGen_MessageReplies.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt32(views);
        }
        if (hasFlag(flags, FLAG_1)) {
            stream.writeInt32(forwards);
        }
        if (hasFlag(flags, FLAG_2)) {
            replies.serializeToStream(stream);
        }
    }
}
