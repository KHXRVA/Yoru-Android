// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_phone_confirmCall extends TLMethod<TLGen_phone_PhoneCall> {
    public static final int constructor = 0x2efe1722;

    public TLGen_InputPhoneCall peer;
    public byte[] g_a;
    public long key_fingerprint;
    public TLGen_PhoneCallProtocol protocol;

    @Override
    public String getName() {
        return "phone.confirmCall";
    }

    @Override
    public TLGen_phone_PhoneCall deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_phone_PhoneCall.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
        stream.writeByteArray(g_a);
        stream.writeInt64(key_fingerprint);
        protocol.serializeToStream(stream);
    }
}
