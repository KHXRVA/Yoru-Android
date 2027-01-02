// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_MessageAction_messageActionPinMessage extends TLGen_MessageAction {
    public static final int constructor = 0x94bd38ed;

    @Override
    public String getName() {
        return "messageActionPinMessage";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
