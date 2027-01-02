// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_WidgetQueryType_widgetQueryTypeData extends TLGen_WidgetQueryType {
    public static final int constructor = 0x16d8cf0b;

    private int flags;
    public boolean with_wallet;

    @Override
    public String getName() {
        return "widgetQueryTypeData";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        with_wallet = hasFlag(flags, FLAG_0);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, with_wallet);
        stream.writeInt32(flags);
    }
}
