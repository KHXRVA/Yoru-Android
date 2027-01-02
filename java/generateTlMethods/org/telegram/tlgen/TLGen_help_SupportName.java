// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_help_SupportName extends TLObject {
    public static final int constructor = 0x8c05f1c9;

    public String name;

    public static TLGen_help_SupportName TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_help_SupportName result = TLGen_help_SupportName.constructor != constructor ? null : new TLGen_help_SupportName();
        return TLdeserialize("help.supportName", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "help.supportName";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        name = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(name);
    }
}
