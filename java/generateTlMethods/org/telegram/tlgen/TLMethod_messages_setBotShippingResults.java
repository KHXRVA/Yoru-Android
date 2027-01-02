// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_messages_setBotShippingResults extends TLMethod<TLEnumObject<TLGen_Bool>> {
    public static final int constructor = 0xe5f672fa;

    private int flags;
    public long query_id;
    public String error;
    public ArrayList<TLGen_ShippingOption> shipping_options;

    @Override
    public String getName() {
        return "messages.setBotShippingResults";
    }

    @Override
    public TLEnumObject<TLGen_Bool> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLEnumObject.TLdeserialize(stream, constructor, exception, TLGen_Bool::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, error != null);
        flags = setFlag(flags, FLAG_1, shipping_options != null);
        stream.writeInt32(flags);
        stream.writeInt64(query_id);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(error);
        }
        if (hasFlag(flags, FLAG_1)) {
            Vector.serialize(stream, shipping_options);
        }
    }
}
