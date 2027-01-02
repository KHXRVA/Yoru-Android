// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_iv;

import java.util.ArrayList;

public class TLGen_PageListOrderedItem_pageListOrderedItemBlocks extends TLGen_PageListOrderedItem {
    public static final int constructor = 0x8ff2d5f0;

    public ArrayList<TL_iv.PageBlock> blocks = new ArrayList<>();
    public String type;

    @Override
    public String getName() {
        return "pageListOrderedItemBlocks";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        checkbox = hasFlag(flags, FLAG_0);
        checked = hasFlag(flags, FLAG_1);
        if (hasFlag(flags, FLAG_2)) {
            num = stream.readString(exception);
        }
        blocks = Vector.deserialize(stream, TL_iv.PageBlock::TLdeserialize, exception);
        if (hasFlag(flags, FLAG_3)) {
            value = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_4)) {
            type = stream.readString(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, checkbox);
        flags = setFlag(flags, FLAG_1, checked);
        flags = setFlag(flags, FLAG_2, num != null);
        flags = setFlag(flags, FLAG_4, type != null);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_2)) {
            stream.writeString(num);
        }
        Vector.serialize(stream, blocks);
        if (hasFlag(flags, FLAG_3)) {
            stream.writeInt32(value);
        }
        if (hasFlag(flags, FLAG_4)) {
            stream.writeString(type);
        }
    }
}
