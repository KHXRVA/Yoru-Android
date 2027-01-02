// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_account;

public final class TLMethod_account_updateBusinessAwayMessage extends TLMethod<TLEnumObject<TLGen_Bool>> {
    public static final int constructor = 0xa26a7fa5;

    private int flags;
    public TL_account.TL_inputBusinessAwayMessage message;

    @Override
    public String getName() {
        return "account.updateBusinessAwayMessage";
    }

    @Override
    public TLEnumObject<TLGen_Bool> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLEnumObject.TLdeserialize(stream, constructor, exception, TLGen_Bool::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, message != null);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_0)) {
            message.serializeToStream(stream);
        }
    }
}
