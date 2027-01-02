// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_account_createBusinessChatLink extends TLMethod<TLGen_BusinessChatLink> {
    public static final int constructor = 0x8851e68e;

    public TLGen_InputBusinessChatLink link;

    @Override
    public String getName() {
        return "account.createBusinessChatLink";
    }

    @Override
    public TLGen_BusinessChatLink deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_BusinessChatLink.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        link.serializeToStream(stream);
    }
}
