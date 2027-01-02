// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_editWidgetData extends TLMethod<TLEnumObject<TLGen_Bool>> {
    public static final int constructor = 0xeac343c0;

    private int flags;
    public long widget_id;
    public String public_data;
    public int cache_time;

    @Override
    public String getName() {
        return "messages.editWidgetData";
    }

    @Override
    public TLEnumObject<TLGen_Bool> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLEnumObject.TLdeserialize(stream, constructor, exception, TLGen_Bool::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        stream.writeInt64(widget_id);
        stream.writeString(public_data);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt32(cache_time);
        }
    }
}
