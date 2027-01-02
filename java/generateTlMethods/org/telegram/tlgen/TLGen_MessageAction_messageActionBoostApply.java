// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_MessageAction_messageActionBoostApply extends TLGen_MessageAction {
    public static final int constructor = 0xcc02aa6d;

    public int boosts;

    @Override
    public String getName() {
        return "messageActionBoostApply";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        boosts = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(boosts);
    }
}
