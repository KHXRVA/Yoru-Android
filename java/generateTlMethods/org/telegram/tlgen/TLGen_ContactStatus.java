// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_ContactStatus extends TLObject {
    public static final int constructor = 0x16d9703b;

    public long user_id;
    public TLGen_UserStatus status;

    public static TLGen_ContactStatus TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_ContactStatus result = TLGen_ContactStatus.constructor != constructor ? null : new TLGen_ContactStatus();
        return TLdeserialize("contactStatus", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "contactStatus";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        user_id = stream.readInt64(exception);
        status = TLGen_UserStatus.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(user_id);
        status.serializeToStream(stream);
    }
}
