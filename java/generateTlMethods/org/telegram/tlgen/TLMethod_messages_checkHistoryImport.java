// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_checkHistoryImport extends TLMethod<TLGen_messages_HistoryImportParsed> {
    public static final int constructor = 0x43fe19f3;

    public String import_head;

    @Override
    public String getName() {
        return "messages.checkHistoryImport";
    }

    @Override
    public TLGen_messages_HistoryImportParsed deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_HistoryImportParsed.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(import_head);
    }
}
