// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_help_Support extends TLObject {
    public static final int constructor = 0x17c6b5f6;

    public String phone_number;
    public TLGen_User user;

    public static TLGen_help_Support TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_help_Support result = TLGen_help_Support.constructor != constructor ? null : new TLGen_help_Support();
        return TLdeserialize("help.support", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "help.support";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        phone_number = stream.readString(exception);
        user = TLGen_User.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(phone_number);
        user.serializeToStream(stream);
    }
}
