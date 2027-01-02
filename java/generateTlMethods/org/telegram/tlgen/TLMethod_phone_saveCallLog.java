// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_phone_saveCallLog extends TLMethod<TLEnumObject<TLGen_Bool>> {
    public static final int constructor = 0x41248786;

    public TLGen_InputPhoneCall peer;
    public TLGen_InputFile file;

    @Override
    public String getName() {
        return "phone.saveCallLog";
    }

    @Override
    public TLEnumObject<TLGen_Bool> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLEnumObject.TLdeserialize(stream, constructor, exception, TLGen_Bool::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
        file.serializeToStream(stream);
    }
}
