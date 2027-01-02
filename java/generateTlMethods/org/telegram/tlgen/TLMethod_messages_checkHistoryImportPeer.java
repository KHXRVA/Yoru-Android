// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_checkHistoryImportPeer extends TLMethod<TLGen_messages_CheckedHistoryImportPeer> {
    public static final int constructor = 0x5dc60f03;

    public TLGen_InputPeer peer;

    @Override
    public String getName() {
        return "messages.checkHistoryImportPeer";
    }

    @Override
    public TLGen_messages_CheckedHistoryImportPeer deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_CheckedHistoryImportPeer.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
    }
}
