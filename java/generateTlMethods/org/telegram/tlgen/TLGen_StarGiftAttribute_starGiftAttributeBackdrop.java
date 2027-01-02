// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public class TLGen_StarGiftAttribute_starGiftAttributeBackdrop extends TLGen_StarGiftAttribute {
    public static final int constructor = 0x9f2504e4;

    public int backdrop_id;
    public int center_color;
    public int edge_color;
    public int pattern_color;
    public int text_color;

    @Override
    public String getName() {
        return "starGiftAttributeBackdrop";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        name = stream.readString(exception);
        backdrop_id = stream.readInt32(exception);
        center_color = stream.readInt32(exception);
        edge_color = stream.readInt32(exception);
        pattern_color = stream.readInt32(exception);
        text_color = stream.readInt32(exception);
        rarity = TLGen_StarGiftAttributeRarity.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(name);
        stream.writeInt32(backdrop_id);
        stream.writeInt32(center_color);
        stream.writeInt32(edge_color);
        stream.writeInt32(pattern_color);
        stream.writeInt32(text_color);
        rarity.serializeToStream(stream);
    }
}
