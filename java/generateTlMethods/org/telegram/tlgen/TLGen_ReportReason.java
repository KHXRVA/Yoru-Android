// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;
import org.telegram.tgnet.TLParseException;

public enum TLGen_ReportReason implements TLEnum {
    inputReportReasonChildAbuse(0xadf44ee3),
    inputReportReasonCopyright(0x9b89f93a),
    inputReportReasonFake(0xf5ddd6e7),
    inputReportReasonGeoIrrelevant(0xdbd4feed),
    inputReportReasonIllegalDrugs(0xa8eb2be),
    inputReportReasonOther(0xc1e4a2b1),
    inputReportReasonPersonalDetails(0x9ec7863d),
    inputReportReasonPornography(0x2e59d922),
    inputReportReasonSpam(0x58dbcab8),
    inputReportReasonViolence(0x1e22c78d);

    private final int constructor;

    TLGen_ReportReason(int constructor) {
        this.constructor = constructor;
    }

    public static TLGen_ReportReason TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_ReportReason result = fromConstructor(constructor);
        if (result == null) {
            TLParseException.doThrowOrLog(stream, "ReportReason", constructor, exception);
        }
        return result;
    }

    private static TLGen_ReportReason fromConstructor(int constructor) {
        switch (constructor) {
            case 0xadf44ee3:
                return inputReportReasonChildAbuse;
            case 0x9b89f93a:
                return inputReportReasonCopyright;
            case 0xf5ddd6e7:
                return inputReportReasonFake;
            case 0xdbd4feed:
                return inputReportReasonGeoIrrelevant;
            case 0xa8eb2be:
                return inputReportReasonIllegalDrugs;
            case 0xc1e4a2b1:
                return inputReportReasonOther;
            case 0x9ec7863d:
                return inputReportReasonPersonalDetails;
            case 0x2e59d922:
                return inputReportReasonPornography;
            case 0x58dbcab8:
                return inputReportReasonSpam;
            case 0x1e22c78d:
                return inputReportReasonViolence;
        }
        return null;
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
