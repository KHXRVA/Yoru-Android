// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_help_getInviteText extends TLMethod<TLGen_help_InviteText> {
    public static final int constructor = 0x4d392343;

    @Override
    public String getName() {
        return "help.getInviteText";
    }

    @Override
    public TLGen_help_InviteText deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_help_InviteText.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
