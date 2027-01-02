// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_phone_requestCall extends TLMethod<TLGen_phone_PhoneCall> {
    public static final int constructor = 0x42ff96ed;

    private int flags;
    public boolean video;
    public TLGen_InputUser user_id;
    public int random_id;
    public byte[] g_a_hash;
    public TLGen_PhoneCallProtocol protocol;

    @Override
    public String getName() {
        return "phone.requestCall";
    }

    @Override
    public TLGen_phone_PhoneCall deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_phone_PhoneCall.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, video);
        stream.writeInt32(flags);
        user_id.serializeToStream(stream);
        stream.writeInt32(random_id);
        stream.writeByteArray(g_a_hash);
        protocol.serializeToStream(stream);
    }
}
