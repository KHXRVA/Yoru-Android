// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_RestrictionReason extends TLObject {
    public static final int constructor = 0xd072acb4;

    public String platform;
    public String reason;
    public String text;

    public static TLGen_RestrictionReason TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_RestrictionReason result = TLGen_RestrictionReason.constructor != constructor ? null : new TLGen_RestrictionReason();
        return TLdeserialize("restrictionReason", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "restrictionReason";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        platform = stream.readString(exception);
        reason = stream.readString(exception);
        text = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(platform);
        stream.writeString(reason);
        stream.writeString(text);
    }
}
