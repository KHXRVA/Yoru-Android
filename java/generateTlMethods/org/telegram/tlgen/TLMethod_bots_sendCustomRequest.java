// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_bots_sendCustomRequest extends TLMethod<TLGen_DataJSON> {
    public static final int constructor = 0xaa2769ed;

    public String custom_method;
    public TLGen_DataJSON params;

    @Override
    public String getName() {
        return "bots.sendCustomRequest";
    }

    @Override
    public TLGen_DataJSON deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_DataJSON.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(custom_method);
        params.serializeToStream(stream);
    }
}
