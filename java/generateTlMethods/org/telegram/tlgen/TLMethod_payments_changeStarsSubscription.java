// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_payments_changeStarsSubscription extends TLMethod<TLEnumObject<TLGen_Bool>> {
    public static final int constructor = 0xc7770878;

    private int flags;
    public TLGen_InputPeer peer;
    public String subscription_id;
    public Boolean canceled;

    @Override
    public String getName() {
        return "payments.changeStarsSubscription";
    }

    @Override
    public TLEnumObject<TLGen_Bool> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLEnumObject.TLdeserialize(stream, constructor, exception, TLGen_Bool::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, canceled != null);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
        stream.writeString(subscription_id);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeBool(canceled);
        }
    }
}
