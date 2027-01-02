// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_MessageAction_messageActionHistoryClear extends TLGen_MessageAction {
    public static final int constructor = 0x9fbab604;

    @Override
    public String getName() {
        return "messageActionHistoryClear";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
