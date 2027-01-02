// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

public final class TLMethod_invokeWithLayer<T extends TLObject> extends TLMethod<T> {
    public static final int constructor = 0xda9b0d0d;

    public int layer;
    public TLMethod<T> query;

    @Override
    public String getName() {
        return "invokeWithLayer";
    }

    @Override
    public T deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return query.deserializeResponseT(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(layer);
        query.serializeToStream(stream);
    }
}
