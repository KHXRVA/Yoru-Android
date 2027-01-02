// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.tl.TL_iv;

public class TLGen_PageListItem_pageListItemText extends TLGen_PageListItem {
    public static final int constructor = 0x2f58683c;

    int flags;
    public TL_iv.RichText text;

    @Override
    public String getName() {
        return "pageListItemText";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        checkbox = hasFlag(flags, FLAG_0);
        checked = hasFlag(flags, FLAG_1);
        text = TL_iv.RichText.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, checkbox);
        flags = setFlag(flags, FLAG_1, checked);
        stream.writeInt32(flags);
        text.serializeToStream(stream);
    }
}
