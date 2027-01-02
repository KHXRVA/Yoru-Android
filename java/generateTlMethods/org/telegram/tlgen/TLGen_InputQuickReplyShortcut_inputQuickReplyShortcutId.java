// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_InputQuickReplyShortcut_inputQuickReplyShortcutId extends TLGen_InputQuickReplyShortcut {
    public static final int constructor = 0x1190cf1;

    public int shortcut_id;

    @Override
    public String getName() {
        return "inputQuickReplyShortcutId";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        shortcut_id = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(shortcut_id);
    }
}
