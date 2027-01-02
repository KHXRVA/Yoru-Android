// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;

public final class TLGen_MessageAction_messageActionPollDeleteAnswer extends TLGen_MessageAction {
    public static final int constructor = 0x399674dc;

    public TLRPC.PollAnswer answer;

    @Override
    public String getName() {
        return "messageActionPollDeleteAnswer";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        answer = TLRPC.PollAnswer.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        answer.serializeToStream(stream);
    }
}
