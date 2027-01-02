// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_account_resolveBusinessChatLink extends TLMethod<TLGen_account_ResolvedBusinessChatLinks> {
    public static final int constructor = 0x5492e5ee;

    public String slug;

    @Override
    public String getName() {
        return "account.resolveBusinessChatLink";
    }

    @Override
    public TLGen_account_ResolvedBusinessChatLinks deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_account_ResolvedBusinessChatLinks.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(slug);
    }
}
