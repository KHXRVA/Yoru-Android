// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_invokeAfterMsgs<T extends TLObject> extends TLMethod<T> {
    public static final int constructor = 0x3dc4b4f0;

    public ArrayList<Long> msg_ids = new ArrayList<>();
    public TLMethod<T> query;

    @Override
    public String getName() {
        return "invokeAfterMsgs";
    }

    @Override
    public T deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return query.deserializeResponseT(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        Vector.serializeLong(stream, msg_ids);
        query.serializeToStream(stream);
    }
}
