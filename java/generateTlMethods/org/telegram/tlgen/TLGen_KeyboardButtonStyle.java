// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_KeyboardButtonStyle extends TLObject {
    public static final int constructor = 0x4fdd3430;

    private int flags;
    public boolean bg_primary;
    public boolean bg_danger;
    public boolean bg_success;
    public long icon;

    public static TLGen_KeyboardButtonStyle TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_KeyboardButtonStyle result = TLGen_KeyboardButtonStyle.constructor != constructor ? null : new TLGen_KeyboardButtonStyle();
        return TLdeserialize("keyboardButtonStyle", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "keyboardButtonStyle";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        bg_primary = hasFlag(flags, FLAG_0);
        bg_danger = hasFlag(flags, FLAG_1);
        bg_success = hasFlag(flags, FLAG_2);
        if (hasFlag(flags, FLAG_3)) {
            icon = stream.readInt64(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, bg_primary);
        flags = setFlag(flags, FLAG_1, bg_danger);
        flags = setFlag(flags, FLAG_2, bg_success);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_3)) {
            stream.writeInt64(icon);
        }
    }
}
