// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_channels_SponsoredMessageReportResult_sponsoredMessageReportResultReported extends TLGen_channels_SponsoredMessageReportResult {
    public static final int constructor = 0xad798849;

    @Override
    public String getName() {
        return "channels.sponsoredMessageReportResultReported";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
