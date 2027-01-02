// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_initHistoryImport extends TLMethod<TLGen_messages_HistoryImport> {
    public static final int constructor = 0x34090c3b;

    public TLGen_InputPeer peer;
    public TLGen_InputFile file;
    public int media_count;

    @Override
    public String getName() {
        return "messages.initHistoryImport";
    }

    @Override
    public TLGen_messages_HistoryImport deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_HistoryImport.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
        file.serializeToStream(stream);
        stream.writeInt32(media_count);
    }
}
