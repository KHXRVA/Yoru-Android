// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_setBotCallbackAnswer extends TLMethod<TLEnumObject<TLGen_Bool>> {
    public static final int constructor = 0xd58f130a;

    private int flags;
    public boolean alert;
    public long query_id;
    public String message;
    public String url;
    public int cache_time;

    @Override
    public String getName() {
        return "messages.setBotCallbackAnswer";
    }

    @Override
    public TLEnumObject<TLGen_Bool> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLEnumObject.TLdeserialize(stream, constructor, exception, TLGen_Bool::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_1, alert);
        flags = setFlag(flags, FLAG_0, message != null);
        flags = setFlag(flags, FLAG_2, url != null);
        stream.writeInt32(flags);
        stream.writeInt64(query_id);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(message);
        }
        if (hasFlag(flags, FLAG_2)) {
            stream.writeString(url);
        }
        stream.writeInt32(cache_time);
    }
}
