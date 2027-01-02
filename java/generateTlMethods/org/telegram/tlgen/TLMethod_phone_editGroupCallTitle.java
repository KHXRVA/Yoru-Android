// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_phone_editGroupCallTitle extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0x1ca6ac0a;

    public TLGen_InputGroupCall call;
    public String title;

    @Override
    public String getName() {
        return "phone.editGroupCallTitle";
    }

    @Override
    public TLGen_Updates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Updates.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        call.serializeToStream(stream);
        stream.writeString(title);
    }
}
