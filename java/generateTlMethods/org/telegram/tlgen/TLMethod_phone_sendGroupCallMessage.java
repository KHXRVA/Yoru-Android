// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;

public final class TLMethod_phone_sendGroupCallMessage extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0xb1d11410;

    public int flags;
    public TLGen_InputGroupCall call;
    public long random_id;
    public TLRPC.TL_textWithEntities message;
    public long allow_paid_stars;
    public TLGen_InputPeer send_as;

    @Override
    public String getName() {
        return "phone.sendGroupCallMessage";
    }

    @Override
    public TLGen_Updates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Updates.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_1, send_as != null);
        stream.writeInt32(flags);
        call.serializeToStream(stream);
        stream.writeInt64(random_id);
        message.serializeToStream(stream);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt64(allow_paid_stars);
        }
        if (hasFlag(flags, FLAG_1)) {
            send_as.serializeToStream(stream);
        }
    }
}
