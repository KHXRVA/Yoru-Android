// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_RichButtonStyle extends TLObject {
    public static final int constructor = 0x3c610bd;

    public int flags;
    public boolean bg_primary;
    public boolean bg_danger;
    public boolean bg_success;
    public boolean link;

    public static TLGen_RichButtonStyle TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_RichButtonStyle result = TLGen_RichButtonStyle.constructor != constructor ? null : new TLGen_RichButtonStyle();
        return TLdeserialize("richButtonStyle", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "richButtonStyle";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        bg_primary = hasFlag(flags, FLAG_0);
        bg_danger = hasFlag(flags, FLAG_1);
        bg_success = hasFlag(flags, FLAG_2);
        link = hasFlag(flags, FLAG_3);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, bg_primary);
        flags = setFlag(flags, FLAG_1, bg_danger);
        flags = setFlag(flags, FLAG_2, bg_success);
        flags = setFlag(flags, FLAG_3, link);
        stream.writeInt32(flags);
    }
}
