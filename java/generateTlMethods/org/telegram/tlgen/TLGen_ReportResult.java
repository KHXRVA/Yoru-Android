// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_ReportResult extends TLObject {
    public static TLGen_ReportResult TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("ReportResult", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_ReportResult fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_ReportResult_reportResultAddComment.constructor:
                return new TLGen_ReportResult_reportResultAddComment();
            case TLGen_ReportResult_reportResultChooseOption.constructor:
                return new TLGen_ReportResult_reportResultChooseOption();
            case TLGen_ReportResult_reportResultReported.constructor:
                return new TLGen_ReportResult_reportResultReported();
        }
        return null;
    }
}
