// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;

public final class TLMethod_account_updateColor extends TLMethod<TLEnumObject<TLGen_Bool>> {
    public static final int constructor = 0x684d214e;

    public int flags;
    public boolean for_profile;
    public TLRPC.PeerColor color;

    @Override
    public String getName() {
        return "account.updateColor";
    }

    @Override
    public TLEnumObject<TLGen_Bool> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLEnumObject.TLdeserialize(stream, constructor, exception, TLGen_Bool::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_1, for_profile);
        flags = setFlag(flags, FLAG_2, color != null);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_2)) {
            color.serializeToStream(stream);
        }
    }
}
