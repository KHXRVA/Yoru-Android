// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_account_getUniqueGiftChatThemes extends TLMethod<TLGen_account_ChatThemes> {
    public static final int constructor = 0xe42ce9c9;

    public String offset;
    public int limit;
    public long hash;

    @Override
    public String getName() {
        return "account.getUniqueGiftChatThemes";
    }

    @Override
    public TLGen_account_ChatThemes deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_account_ChatThemes.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(offset);
        stream.writeInt32(limit);
        stream.writeInt64(hash);
    }
}
