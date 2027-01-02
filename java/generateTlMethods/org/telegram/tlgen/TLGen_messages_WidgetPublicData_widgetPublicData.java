// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_messages_WidgetPublicData_widgetPublicData extends TLGen_messages_WidgetPublicData {
    public static final int constructor = 0x4493bff;

    public long hash;
    public String data;

    @Override
    public String getName() {
        return "messages.widgetPublicData";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        hash = stream.readInt64(exception);
        data = stream.readString(exception);
        period = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(hash);
        stream.writeString(data);
        stream.writeInt32(period);
    }
}
