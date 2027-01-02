// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

public final class TLMethod_invokeWithMessagesRange<T extends TLObject> extends TLMethod<T> {
    public static final int constructor = 0x365275f2;

    public TLGen_MessageRange range;
    public TLMethod<T> query;

    @Override
    public String getName() {
        return "invokeWithMessagesRange";
    }

    @Override
    public T deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return query.deserializeResponseT(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        range.serializeToStream(stream);
        query.serializeToStream(stream);
    }
}
