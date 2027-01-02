// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_getMyStickers extends TLMethod<TLGen_messages_MyStickers> {
    public static final int constructor = 0xd0b5e1fc;

    public long offset_id;
    public int limit;

    @Override
    public String getName() {
        return "messages.getMyStickers";
    }

    @Override
    public TLGen_messages_MyStickers deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_MyStickers.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(offset_id);
        stream.writeInt32(limit);
    }
}
