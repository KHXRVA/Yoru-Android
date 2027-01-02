// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;

public final class TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionChangeEmojiStatus extends TLGen_ChannelAdminLogEventAction {
    public static final int constructor = 0x3ea9feb1;

    public TLRPC.EmojiStatus prev_value;
    public TLRPC.EmojiStatus new_value;

    @Override
    public String getName() {
        return "channelAdminLogEventActionChangeEmojiStatus";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        prev_value = TLRPC.EmojiStatus.TLdeserialize(stream, stream.readInt32(exception), exception);
        new_value = TLRPC.EmojiStatus.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        prev_value.serializeToStream(stream);
        new_value.serializeToStream(stream);
    }
}
