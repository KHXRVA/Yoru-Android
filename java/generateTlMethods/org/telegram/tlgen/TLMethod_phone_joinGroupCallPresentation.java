// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_phone_joinGroupCallPresentation extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0xcbea6bc4;

    public TLGen_InputGroupCall call;
    public TLGen_DataJSON params;

    @Override
    public String getName() {
        return "phone.joinGroupCallPresentation";
    }

    @Override
    public TLGen_Updates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Updates.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        call.serializeToStream(stream);
        params.serializeToStream(stream);
    }
}
