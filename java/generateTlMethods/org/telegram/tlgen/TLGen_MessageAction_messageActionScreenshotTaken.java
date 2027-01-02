// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_MessageAction_messageActionScreenshotTaken extends TLGen_MessageAction {
    public static final int constructor = 0x4792929b;

    @Override
    public String getName() {
        return "messageActionScreenshotTaken";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
