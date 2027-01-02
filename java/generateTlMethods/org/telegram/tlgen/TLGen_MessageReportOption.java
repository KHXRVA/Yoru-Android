// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_MessageReportOption extends TLObject {
    public static final int constructor = 0x7903e3d9;

    public String text;
    public byte[] option;

    public static TLGen_MessageReportOption TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_MessageReportOption result = TLGen_MessageReportOption.constructor != constructor ? null : new TLGen_MessageReportOption();
        return TLdeserialize("messageReportOption", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "messageReportOption";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        text = stream.readString(exception);
        option = stream.readByteArray(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(text);
        stream.writeByteArray(option);
    }
}
