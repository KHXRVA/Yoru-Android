// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;

public final class TLMethod_bots_updateUserEmojiStatus extends TLMethod<TLEnumObject<TLGen_Bool>> {
    public static final int constructor = 0xed9f30c5;

    public TLGen_InputUser user_id;
    public TLRPC.EmojiStatus emoji_status;

    @Override
    public String getName() {
        return "bots.updateUserEmojiStatus";
    }

    @Override
    public TLEnumObject<TLGen_Bool> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLEnumObject.TLdeserialize(stream, constructor, exception, TLGen_Bool::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        user_id.serializeToStream(stream);
        emoji_status.serializeToStream(stream);
    }
}
