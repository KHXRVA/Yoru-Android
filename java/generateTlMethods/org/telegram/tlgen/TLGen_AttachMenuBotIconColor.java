// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_AttachMenuBotIconColor extends TLObject {
    public static final int constructor = 0x4576f3f0;

    public String name;
    public int color;

    public static TLGen_AttachMenuBotIconColor TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_AttachMenuBotIconColor result = TLGen_AttachMenuBotIconColor.constructor != constructor ? null : new TLGen_AttachMenuBotIconColor();
        return TLdeserialize("attachMenuBotIconColor", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "attachMenuBotIconColor";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        name = stream.readString(exception);
        color = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(name);
        stream.writeInt32(color);
    }
}
