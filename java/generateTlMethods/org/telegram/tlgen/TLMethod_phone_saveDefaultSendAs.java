// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_phone_saveDefaultSendAs extends TLMethod<TLEnumObject<TLGen_Bool>> {
    public static final int constructor = 0x4167add1;

    public TLGen_InputGroupCall call;
    public TLGen_InputPeer send_as;

    @Override
    public String getName() {
        return "phone.saveDefaultSendAs";
    }

    @Override
    public TLEnumObject<TLGen_Bool> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLEnumObject.TLdeserialize(stream, constructor, exception, TLGen_Bool::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        call.serializeToStream(stream);
        send_as.serializeToStream(stream);
    }
}
