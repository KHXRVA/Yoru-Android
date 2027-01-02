// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_ReportResult_reportResultChooseOption extends TLGen_ReportResult {
    public static final int constructor = 0xf0e4e0b6;

    public String title;
    public ArrayList<TLGen_MessageReportOption> options = new ArrayList<>();

    @Override
    public String getName() {
        return "reportResultChooseOption";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        title = stream.readString(exception);
        options = Vector.deserialize(stream, TLGen_MessageReportOption::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(title);
        Vector.serialize(stream, options);
    }
}
