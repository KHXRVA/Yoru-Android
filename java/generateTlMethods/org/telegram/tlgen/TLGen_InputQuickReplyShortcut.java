// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_InputQuickReplyShortcut extends TLObject {
    public static TLGen_InputQuickReplyShortcut TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("InputQuickReplyShortcut", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_InputQuickReplyShortcut fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_InputQuickReplyShortcut_inputQuickReplyShortcut.constructor:
                return new TLGen_InputQuickReplyShortcut_inputQuickReplyShortcut();
            case TLGen_InputQuickReplyShortcut_inputQuickReplyShortcutId.constructor:
                return new TLGen_InputQuickReplyShortcut_inputQuickReplyShortcutId();
        }
        return null;
    }
}
