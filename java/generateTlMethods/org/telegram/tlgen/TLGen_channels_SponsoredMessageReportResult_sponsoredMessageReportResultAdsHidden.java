// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_channels_SponsoredMessageReportResult_sponsoredMessageReportResultAdsHidden extends TLGen_channels_SponsoredMessageReportResult {
    public static final int constructor = 0x3e3bcf2f;

    @Override
    public String getName() {
        return "channels.sponsoredMessageReportResultAdsHidden";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
