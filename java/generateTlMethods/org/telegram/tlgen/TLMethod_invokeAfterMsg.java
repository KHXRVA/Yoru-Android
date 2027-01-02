// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

public final class TLMethod_invokeAfterMsg<T extends TLObject> extends TLMethod<T> {
    public static final int constructor = 0xcb9f372d;

    public long msg_id;
    public TLMethod<T> query;

    @Override
    public String getName() {
        return "invokeAfterMsg";
    }

    @Override
    public T deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return query.deserializeResponseT(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(msg_id);
        query.serializeToStream(stream);
    }
}
