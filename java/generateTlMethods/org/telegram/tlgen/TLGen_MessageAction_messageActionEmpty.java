// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public class TLGen_MessageAction_messageActionEmpty extends TLGen_MessageAction {
    public static final int constructor = 0xb6aef7b0;

    @Override
    public String getName() {
        return "messageActionEmpty";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
