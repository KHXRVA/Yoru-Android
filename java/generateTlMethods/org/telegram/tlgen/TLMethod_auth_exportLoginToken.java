// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_auth_exportLoginToken extends TLMethod<TLGen_auth_LoginToken> {
    public static final int constructor = 0xb7e085fe;

    public int api_id;
    public String api_hash;
    public ArrayList<Long> except_ids = new ArrayList<>();

    @Override
    public String getName() {
        return "auth.exportLoginToken";
    }

    @Override
    public TLGen_auth_LoginToken deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_auth_LoginToken.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(api_id);
        stream.writeString(api_hash);
        Vector.serializeLong(stream, except_ids);
    }
}
