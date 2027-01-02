// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_phone_getGroupCallJoinAs extends TLMethod<TLGen_phone_JoinAsPeers> {
    public static final int constructor = 0xef7c213a;

    public TLGen_InputPeer peer;

    @Override
    public String getName() {
        return "phone.getGroupCallJoinAs";
    }

    @Override
    public TLGen_phone_JoinAsPeers deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_phone_JoinAsPeers.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
    }
}
