// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_StarGiftBackground extends TLObject {
    public static final int constructor = 0xaff56398;

    public int center_color;
    public int edge_color;
    public int text_color;

    public static TLGen_StarGiftBackground TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_StarGiftBackground result = TLGen_StarGiftBackground.constructor != constructor ? null : new TLGen_StarGiftBackground();
        return TLdeserialize("starGiftBackground", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "starGiftBackground";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        center_color = stream.readInt32(exception);
        edge_color = stream.readInt32(exception);
        text_color = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(center_color);
        stream.writeInt32(edge_color);
        stream.writeInt32(text_color);
    }
}
