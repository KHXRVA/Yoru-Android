// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_reportSponsoredMessage extends TLMethod<TLGen_channels_SponsoredMessageReportResult> {
    public static final int constructor = 0x12cbf0c4;

    public byte[] random_id;
    public byte[] option;

    @Override
    public String getName() {
        return "messages.reportSponsoredMessage";
    }

    @Override
    public TLGen_channels_SponsoredMessageReportResult deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_channels_SponsoredMessageReportResult.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeByteArray(random_id);
        stream.writeByteArray(option);
    }
}
