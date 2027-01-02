// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;

public final class TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionEditMessage extends TLGen_ChannelAdminLogEventAction {
    public static final int constructor = 0x709b2405;

    public TLRPC.Message prev_message;
    public TLRPC.Message new_message;

    @Override
    public String getName() {
        return "channelAdminLogEventActionEditMessage";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        prev_message = TLRPC.Message.TLdeserialize(stream, stream.readInt32(exception), exception);
        new_message = TLRPC.Message.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        prev_message.serializeToStream(stream);
        new_message.serializeToStream(stream);
    }
}
