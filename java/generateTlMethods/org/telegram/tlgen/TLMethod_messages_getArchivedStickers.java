// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_getArchivedStickers extends TLMethod<TLGen_messages_ArchivedStickers> {
    public static final int constructor = 0x57f17692;

    private int flags;
    public boolean masks;
    public boolean emojis;
    public long offset_id;
    public int limit;

    @Override
    public String getName() {
        return "messages.getArchivedStickers";
    }

    @Override
    public TLGen_messages_ArchivedStickers deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_ArchivedStickers.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, masks);
        flags = setFlag(flags, FLAG_1, emojis);
        stream.writeInt32(flags);
        stream.writeInt64(offset_id);
        stream.writeInt32(limit);
    }
}
