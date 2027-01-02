// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_RecentStory extends TLObject {
    public static final int constructor = 0x711d692d;

    public int flags;
    public boolean live;
    public int max_id;

    public static TLGen_RecentStory TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_RecentStory result = TLGen_RecentStory.constructor != constructor ? null : new TLGen_RecentStory();
        return TLdeserialize("recentStory", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "recentStory";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        live = hasFlag(flags, FLAG_0);
        if (hasFlag(flags, FLAG_1)) {
            max_id = stream.readInt32(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, live);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_1)) {
            stream.writeInt32(max_id);
        }
    }
}
