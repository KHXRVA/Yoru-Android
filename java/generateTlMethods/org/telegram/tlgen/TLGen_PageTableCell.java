// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;

public final class TLGen_PageTableCell extends TLObject {
    public static final int constructor = 0x34566b6a;

    public int flags;
    public boolean header;
    public boolean align_center;
    public boolean align_right;
    public boolean valign_middle;
    public boolean valign_bottom;
    public TL_iv.RichText text;
    public int colspan;
    public int rowspan;

    public static TLGen_PageTableCell TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_PageTableCell result = TLGen_PageTableCell.constructor != constructor ? null : new TLGen_PageTableCell();
        return TLdeserialize("pageTableCell", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "pageTableCell";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        header = hasFlag(flags, FLAG_0);
        align_center = hasFlag(flags, FLAG_3);
        align_right = hasFlag(flags, FLAG_4);
        valign_middle = hasFlag(flags, FLAG_5);
        valign_bottom = hasFlag(flags, FLAG_6);
        if (hasFlag(flags, FLAG_7)) {
            text = TL_iv.RichText.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_1)) {
            colspan = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_2)) {
            rowspan = stream.readInt32(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, header);
        flags = setFlag(flags, FLAG_3, align_center);
        flags = setFlag(flags, FLAG_4, align_right);
        flags = setFlag(flags, FLAG_5, valign_middle);
        flags = setFlag(flags, FLAG_6, valign_bottom);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_7)) {
            text.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_1)) {
            stream.writeInt32(colspan);
        }
        if (hasFlag(flags, FLAG_2)) {
            stream.writeInt32(rowspan);
        }
    }
}
