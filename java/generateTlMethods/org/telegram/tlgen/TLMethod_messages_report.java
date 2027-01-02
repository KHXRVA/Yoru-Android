// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_messages_report extends TLMethod<TLGen_ReportResult> {
    public static final int constructor = 0xfc78af9b;

    public TLGen_InputPeer peer;
    public ArrayList<Integer> id = new ArrayList<>();
    public byte[] option;
    public String message;

    @Override
    public String getName() {
        return "messages.report";
    }

    @Override
    public TLGen_ReportResult deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_ReportResult.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
        Vector.serializeInt(stream, id);
        stream.writeByteArray(option);
        stream.writeString(message);
    }
}
