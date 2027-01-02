// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_messages_CheckedHistoryImportPeer extends TLObject {
    public static final int constructor = 0xa24de717;

    public String confirm_text;

    public static TLGen_messages_CheckedHistoryImportPeer TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_messages_CheckedHistoryImportPeer result = TLGen_messages_CheckedHistoryImportPeer.constructor != constructor ? null : new TLGen_messages_CheckedHistoryImportPeer();
        return TLdeserialize("messages.checkedHistoryImportPeer", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "messages.checkedHistoryImportPeer";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        confirm_text = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(confirm_text);
    }
}
