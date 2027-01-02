// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_ShareThemeBackdropOption extends TLObject {
    public static final int constructor = 0x45c1d652;

    public int backdrop_id;
    public String name;
    public int center_color;
    public int edge_color;
    public int pattern_color;
    public int text_color;

    public static TLGen_ShareThemeBackdropOption TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_ShareThemeBackdropOption result = TLGen_ShareThemeBackdropOption.constructor != constructor ? null : new TLGen_ShareThemeBackdropOption();
        return TLdeserialize("shareThemeBackdropOption", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "shareThemeBackdropOption";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        backdrop_id = stream.readInt32(exception);
        name = stream.readString(exception);
        center_color = stream.readInt32(exception);
        edge_color = stream.readInt32(exception);
        pattern_color = stream.readInt32(exception);
        text_color = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(backdrop_id);
        stream.writeString(name);
        stream.writeInt32(center_color);
        stream.writeInt32(edge_color);
        stream.writeInt32(pattern_color);
        stream.writeInt32(text_color);
    }
}
