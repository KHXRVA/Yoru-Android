// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;

public final class TLGen_Update_updateUserEmojiStatus extends TLGen_Update {
    public static final int constructor = 0x28373599;

    public long user_id;
    public TLRPC.EmojiStatus emoji_status;

    @Override
    public String getName() {
        return "updateUserEmojiStatus";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        user_id = stream.readInt64(exception);
        emoji_status = TLRPC.EmojiStatus.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(user_id);
        emoji_status.serializeToStream(stream);
    }
}
