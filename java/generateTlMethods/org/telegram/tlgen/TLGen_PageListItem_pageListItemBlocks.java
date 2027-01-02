// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_iv;

import java.util.ArrayList;

public class TLGen_PageListItem_pageListItemBlocks extends TLGen_PageListItem {
    public static final int constructor = 0x63ca67aa;

    int flags;
    public ArrayList<TL_iv.PageBlock> blocks = new ArrayList<>();

    @Override
    public String getName() {
        return "pageListItemBlocks";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        checkbox = hasFlag(flags, FLAG_0);
        checked = hasFlag(flags, FLAG_1);
        blocks = Vector.deserialize(stream, TL_iv.PageBlock::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, checkbox);
        flags = setFlag(flags, FLAG_1, checked);
        stream.writeInt32(flags);
        Vector.serialize(stream, blocks);
    }
}
