// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_auth_initFirebasePnvLogin extends TLMethod<TLGen_auth_FirebasePnvIntent> {
    public static final int constructor = 0x644f15c0;

    private int flags;
    public ArrayList<Long> except_ids;
    public int api_id;
    public String api_hash;

    @Override
    public String getName() {
        return "auth.initFirebasePnvLogin";
    }

    @Override
    public TLGen_auth_FirebasePnvIntent deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_auth_FirebasePnvIntent.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, except_ids != null);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_0)) {
            Vector.serializeLong(stream, except_ids);
        }
        stream.writeInt32(api_id);
        stream.writeString(api_hash);
    }
}
