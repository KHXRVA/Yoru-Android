// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_getStickers extends TLMethod<TLGen_messages_Stickers> {
    public static final int constructor = 0xd5a5d3a1;

    public String emoticon;
    public long hash;

    @Override
    public String getName() {
        return "messages.getStickers";
    }

    @Override
    public TLGen_messages_Stickers deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_Stickers.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(emoticon);
        stream.writeInt64(hash);
    }
}
