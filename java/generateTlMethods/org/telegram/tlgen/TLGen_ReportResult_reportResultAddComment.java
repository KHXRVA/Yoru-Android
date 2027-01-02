// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_ReportResult_reportResultAddComment extends TLGen_ReportResult {
    public static final int constructor = 0x6f09ac31;

    private int flags;
    public boolean optional;
    public byte[] option;

    @Override
    public String getName() {
        return "reportResultAddComment";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        optional = hasFlag(flags, FLAG_0);
        option = stream.readByteArray(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, optional);
        stream.writeInt32(flags);
        stream.writeByteArray(option);
    }
}
