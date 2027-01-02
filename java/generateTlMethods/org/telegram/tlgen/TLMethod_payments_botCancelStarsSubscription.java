// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_payments_botCancelStarsSubscription extends TLMethod<TLEnumObject<TLGen_Bool>> {
    public static final int constructor = 0x6dfa0622;

    private int flags;
    public boolean restore;
    public TLGen_InputUser user_id;
    public String charge_id;

    @Override
    public String getName() {
        return "payments.botCancelStarsSubscription";
    }

    @Override
    public TLEnumObject<TLGen_Bool> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLEnumObject.TLdeserialize(stream, constructor, exception, TLGen_Bool::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, restore);
        stream.writeInt32(flags);
        user_id.serializeToStream(stream);
        stream.writeString(charge_id);
    }
}
