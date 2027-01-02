// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.tl.TL_iv;

public class TLGen_PageListOrderedItem_pageListOrderedItemText extends TLGen_PageListOrderedItem {
    public static final int constructor = 0x15031189;

    public TL_iv.RichText text;
    public String type;

    @Override
    public String getName() {
        return "pageListOrderedItemText";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        checkbox = hasFlag(flags, FLAG_0);
        checked = hasFlag(flags, FLAG_1);
        if (hasFlag(flags, FLAG_2)) {
            num = stream.readString(exception);
        }
        text = TL_iv.RichText.TLdeserialize(stream, stream.readInt32(exception), exception);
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
        text.serializeToStream(stream);
        if (hasFlag(flags, FLAG_3)) {
            stream.writeInt32(value);
        }
        if (hasFlag(flags, FLAG_4)) {
            stream.writeString(type);
        }
    }
}
