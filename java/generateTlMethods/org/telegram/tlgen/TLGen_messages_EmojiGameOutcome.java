// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_messages_EmojiGameOutcome extends TLObject {
    public static final int constructor = 0xda2ad647;

    public byte[] seed;
    public long stake_ton_amount;
    public long ton_amount;

    public static TLGen_messages_EmojiGameOutcome TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_messages_EmojiGameOutcome result = TLGen_messages_EmojiGameOutcome.constructor != constructor ? null : new TLGen_messages_EmojiGameOutcome();
        return TLdeserialize("messages.emojiGameOutcome", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "messages.emojiGameOutcome";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        seed = stream.readByteArray(exception);
        stake_ton_amount = stream.readInt64(exception);
        ton_amount = stream.readInt64(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeByteArray(seed);
        stream.writeInt64(stake_ton_amount);
        stream.writeInt64(ton_amount);
    }
}
