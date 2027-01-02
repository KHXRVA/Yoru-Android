// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_phone_exportGroupCallInvite extends TLMethod<TLGen_phone_ExportedGroupCallInvite> {
    public static final int constructor = 0xe6aa647f;

    private int flags;
    public boolean can_self_unmute;
    public TLGen_InputGroupCall call;

    @Override
    public String getName() {
        return "phone.exportGroupCallInvite";
    }

    @Override
    public TLGen_phone_ExportedGroupCallInvite deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_phone_ExportedGroupCallInvite.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, can_self_unmute);
        stream.writeInt32(flags);
        call.serializeToStream(stream);
    }
}
