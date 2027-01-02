// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;

public final class TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionDeleteMessage extends TLGen_ChannelAdminLogEventAction {
    public static final int constructor = 0x42e047bb;

    public TLRPC.Message message;

    @Override
    public String getName() {
        return "channelAdminLogEventActionDeleteMessage";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        message = TLRPC.Message.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        message.serializeToStream(stream);
    }
}
