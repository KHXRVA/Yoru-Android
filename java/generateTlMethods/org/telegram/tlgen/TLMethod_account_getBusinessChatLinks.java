// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_account_getBusinessChatLinks extends TLMethod<TLGen_account_BusinessChatLinks> {
    public static final int constructor = 0x6f70dde1;

    @Override
    public String getName() {
        return "account.getBusinessChatLinks";
    }

    @Override
    public TLGen_account_BusinessChatLinks deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_account_BusinessChatLinks.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
