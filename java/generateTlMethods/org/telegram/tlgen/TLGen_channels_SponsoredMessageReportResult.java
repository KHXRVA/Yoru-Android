// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_channels_SponsoredMessageReportResult extends TLObject {
    public static TLGen_channels_SponsoredMessageReportResult TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("channels.SponsoredMessageReportResult", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_channels_SponsoredMessageReportResult fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_channels_SponsoredMessageReportResult_sponsoredMessageReportResultAdsHidden.constructor:
                return new TLGen_channels_SponsoredMessageReportResult_sponsoredMessageReportResultAdsHidden();
            case TLGen_channels_SponsoredMessageReportResult_sponsoredMessageReportResultChooseOption.constructor:
                return new TLGen_channels_SponsoredMessageReportResult_sponsoredMessageReportResultChooseOption();
            case TLGen_channels_SponsoredMessageReportResult_sponsoredMessageReportResultReported.constructor:
                return new TLGen_channels_SponsoredMessageReportResult_sponsoredMessageReportResultReported();
        }
        return null;
    }
}
