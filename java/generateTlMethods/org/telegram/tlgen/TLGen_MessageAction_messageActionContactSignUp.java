// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_MessageAction_messageActionContactSignUp extends TLGen_MessageAction {
    public static final int constructor = 0xf3f25f76;

    @Override
    public String getName() {
        return "messageActionContactSignUp";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
