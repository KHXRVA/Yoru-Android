// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_account_toggleNoPaidMessagesException extends TLMethod<TLEnumObject<TLGen_Bool>> {
    public static final int constructor = 0xfe2eda76;

    private int flags;
    public boolean refund_charged;
    public boolean require_payment;
    public TLGen_InputPeer parent_peer;
    public TLGen_InputUser user_id;

    @Override
    public String getName() {
        return "account.toggleNoPaidMessagesException";
    }

    @Override
    public TLEnumObject<TLGen_Bool> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLEnumObject.TLdeserialize(stream, constructor, exception, TLGen_Bool::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, refund_charged);
        flags = setFlag(flags, FLAG_2, require_payment);
        flags = setFlag(flags, FLAG_1, parent_peer != null);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_1)) {
            parent_peer.serializeToStream(stream);
        }
        user_id.serializeToStream(stream);
    }
}
