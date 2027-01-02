// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_ReportResult_reportResultReported extends TLGen_ReportResult {
    public static final int constructor = 0x8db33c4b;

    @Override
    public String getName() {
        return "reportResultReported";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
