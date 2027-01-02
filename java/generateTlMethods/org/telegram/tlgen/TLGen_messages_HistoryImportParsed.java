// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_messages_HistoryImportParsed extends TLObject {
    public static final int constructor = 0x5e0fb7b9;

    private int flags;
    public boolean pm;
    public boolean group;
    public String title;

    public static TLGen_messages_HistoryImportParsed TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_messages_HistoryImportParsed result = TLGen_messages_HistoryImportParsed.constructor != constructor ? null : new TLGen_messages_HistoryImportParsed();
        return TLdeserialize("messages.historyImportParsed", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "messages.historyImportParsed";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        pm = hasFlag(flags, FLAG_0);
        group = hasFlag(flags, FLAG_1);
        if (hasFlag(flags, FLAG_2)) {
            title = stream.readString(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, pm);
        flags = setFlag(flags, FLAG_1, group);
        flags = setFlag(flags, FLAG_2, title != null);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_2)) {
            stream.writeString(title);
        }
    }
}
