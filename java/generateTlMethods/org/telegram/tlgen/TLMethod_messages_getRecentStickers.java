// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_getRecentStickers extends TLMethod<TLGen_messages_RecentStickers> {
    public static final int constructor = 0x9da9403b;

    private int flags;
    public boolean attached;
    public long hash;

    @Override
    public String getName() {
        return "messages.getRecentStickers";
    }

    @Override
    public TLGen_messages_RecentStickers deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_RecentStickers.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, attached);
        stream.writeInt32(flags);
        stream.writeInt64(hash);
    }
}
