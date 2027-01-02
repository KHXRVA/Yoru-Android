// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

public final class TLMethod_invokeWithoutUpdates<T extends TLObject> extends TLMethod<T> {
    public static final int constructor = 0xbf9459b7;

    public TLMethod<T> query;

    @Override
    public String getName() {
        return "invokeWithoutUpdates";
    }

    @Override
    public T deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return query.deserializeResponseT(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        query.serializeToStream(stream);
    }
}
