// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_account_registerDevice extends TLMethod<TLEnumObject<TLGen_Bool>> {
    public static final int constructor = 0xec86017a;

    private int flags;
    public boolean no_muted;
    public int token_type;
    public String token;
    public boolean app_sandbox;
    public byte[] secret;
    public ArrayList<Long> other_uids = new ArrayList<>();

    @Override
    public String getName() {
        return "account.registerDevice";
    }

    @Override
    public TLEnumObject<TLGen_Bool> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLEnumObject.TLdeserialize(stream, constructor, exception, TLGen_Bool::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, no_muted);
        stream.writeInt32(flags);
        stream.writeInt32(token_type);
        stream.writeString(token);
        stream.writeBool(app_sandbox);
        stream.writeByteArray(secret);
        Vector.serializeLong(stream, other_uids);
    }
}
