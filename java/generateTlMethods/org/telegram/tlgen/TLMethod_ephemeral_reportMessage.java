// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_ephemeral_reportMessage extends TLMethod<TLGen_ReportResult> {
    public static final int constructor = 0x8704f2bf;

    public TLGen_InputPeer peer;
    public int id;
    public byte[] option;
    public String message;

    @Override
    public String getName() {
        return "ephemeral.reportMessage";
    }

    @Override
    public TLGen_ReportResult deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_ReportResult.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
        stream.writeInt32(id);
        stream.writeByteArray(option);
        stream.writeString(message);
    }
}
