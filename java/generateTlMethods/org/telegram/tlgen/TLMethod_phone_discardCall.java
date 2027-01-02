// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_phone_discardCall extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0xb2cbc1c0;

    private int flags;
    public boolean video;
    public TLGen_InputPhoneCall peer;
    public int duration;
    public TLGen_PhoneCallDiscardReason reason;
    public long connection_id;

    @Override
    public String getName() {
        return "phone.discardCall";
    }

    @Override
    public TLGen_Updates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Updates.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, video);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
        stream.writeInt32(duration);
        reason.serializeToStream(stream);
        stream.writeInt64(connection_id);
    }
}
