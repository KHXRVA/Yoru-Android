// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_MessageAction_messageActionSuggestedPostRefund extends TLGen_MessageAction {
    public static final int constructor = 0x69f916f8;

    public boolean payer_initiated;

    @Override
    public String getName() {
        return "messageActionSuggestedPostRefund";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        payer_initiated = hasFlag(flags, FLAG_0);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, payer_initiated);
        stream.writeInt32(flags);
    }
}
