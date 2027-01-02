// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_help_InviteText extends TLObject {
    public static final int constructor = 0x18cb9f78;

    public String message;

    public static TLGen_help_InviteText TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_help_InviteText result = TLGen_help_InviteText.constructor != constructor ? null : new TLGen_help_InviteText();
        return TLdeserialize("help.inviteText", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "help.inviteText";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        message = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(message);
    }
}
