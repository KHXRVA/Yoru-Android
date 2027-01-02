// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_InputQuickReplyShortcut_inputQuickReplyShortcut extends TLGen_InputQuickReplyShortcut {
    public static final int constructor = 0x24596d41;

    public String shortcut;

    @Override
    public String getName() {
        return "inputQuickReplyShortcut";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        shortcut = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(shortcut);
    }
}
