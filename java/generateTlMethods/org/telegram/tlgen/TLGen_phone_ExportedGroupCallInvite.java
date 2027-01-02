// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_phone_ExportedGroupCallInvite extends TLObject {
    public static final int constructor = 0x204bd158;

    public String link;

    public static TLGen_phone_ExportedGroupCallInvite TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_phone_ExportedGroupCallInvite result = TLGen_phone_ExportedGroupCallInvite.constructor != constructor ? null : new TLGen_phone_ExportedGroupCallInvite();
        return TLdeserialize("phone.exportedGroupCallInvite", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "phone.exportedGroupCallInvite";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        link = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(link);
    }
}
