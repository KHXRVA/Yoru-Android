// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_messages_HistoryImport extends TLObject {
    public static final int constructor = 0x1662af0b;

    public long id;

    public static TLGen_messages_HistoryImport TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_messages_HistoryImport result = TLGen_messages_HistoryImport.constructor != constructor ? null : new TLGen_messages_HistoryImport();
        return TLdeserialize("messages.historyImport", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "messages.historyImport";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        id = stream.readInt64(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(id);
    }
}
