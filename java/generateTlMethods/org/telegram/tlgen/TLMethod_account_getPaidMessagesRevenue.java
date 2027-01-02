// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_account_getPaidMessagesRevenue extends TLMethod<TLGen_account_PaidMessagesRevenue> {
    public static final int constructor = 0x19ba4a67;

    private int flags;
    public TLGen_InputPeer parent_peer;
    public TLGen_InputUser user_id;

    @Override
    public String getName() {
        return "account.getPaidMessagesRevenue";
    }

    @Override
    public TLGen_account_PaidMessagesRevenue deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_account_PaidMessagesRevenue.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, parent_peer != null);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_0)) {
            parent_peer.serializeToStream(stream);
        }
        user_id.serializeToStream(stream);
    }
}
