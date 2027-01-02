// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_phone_saveCallDebug extends TLMethod<TLEnumObject<TLGen_Bool>> {
    public static final int constructor = 0x277add7e;

    public TLGen_InputPhoneCall peer;
    public TLGen_DataJSON debug;

    @Override
    public String getName() {
        return "phone.saveCallDebug";
    }

    @Override
    public TLEnumObject<TLGen_Bool> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLEnumObject.TLdeserialize(stream, constructor, exception, TLGen_Bool::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
        debug.serializeToStream(stream);
    }
}
