// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_channels_SponsoredMessageReportResult_sponsoredMessageReportResultChooseOption extends TLGen_channels_SponsoredMessageReportResult {
    public static final int constructor = 0x846f9e42;

    public String title;
    public ArrayList<TLGen_SponsoredMessageReportOption> options = new ArrayList<>();

    @Override
    public String getName() {
        return "channels.sponsoredMessageReportResultChooseOption";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        title = stream.readString(exception);
        options = Vector.deserialize(stream, TLGen_SponsoredMessageReportOption::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(title);
        Vector.serialize(stream, options);
    }
}
