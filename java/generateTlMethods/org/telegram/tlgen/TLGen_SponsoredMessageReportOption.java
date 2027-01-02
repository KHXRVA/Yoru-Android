// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_SponsoredMessageReportOption extends TLObject {
    public static final int constructor = 0x430d3150;

    public String text;
    public byte[] option;

    public static TLGen_SponsoredMessageReportOption TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_SponsoredMessageReportOption result = TLGen_SponsoredMessageReportOption.constructor != constructor ? null : new TLGen_SponsoredMessageReportOption();
        return TLdeserialize("sponsoredMessageReportOption", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "sponsoredMessageReportOption";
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
