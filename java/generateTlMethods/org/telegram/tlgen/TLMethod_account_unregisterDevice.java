// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_account_unregisterDevice extends TLMethod<TLEnumObject<TLGen_Bool>> {
    public static final int constructor = 0x6a0d3206;

    public int token_type;
    public String token;
    public ArrayList<Long> other_uids = new ArrayList<>();

    @Override
    public String getName() {
        return "account.unregisterDevice";
    }

    @Override
    public TLEnumObject<TLGen_Bool> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLEnumObject.TLdeserialize(stream, constructor, exception, TLGen_Bool::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(token_type);
        stream.writeString(token);
        Vector.serializeLong(stream, other_uids);
    }
}
