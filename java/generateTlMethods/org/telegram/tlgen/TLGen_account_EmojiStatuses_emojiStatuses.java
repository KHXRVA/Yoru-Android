// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

public final class TLGen_account_EmojiStatuses_emojiStatuses extends TLGen_account_EmojiStatuses {
    public static final int constructor = 0x90c467d1;

    @Override
    public String getName() {
        return "account.emojiStatuses";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        hash = stream.readInt64(exception);
        statuses = Vector.deserialize(stream, TLRPC.EmojiStatus::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(hash);
        Vector.serialize(stream, statuses);
    }
}
