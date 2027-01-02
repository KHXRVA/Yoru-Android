// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_ephemeral_getWelcomeMessages extends TLMethod<TLGen_ephemeral_WelcomeMessages> {
    public static final int constructor = 0xdb9ac18d;

    public TLGen_InputPeer peer;
    public long hash;

    @Override
    public String getName() {
        return "ephemeral.getWelcomeMessages";
    }

    @Override
    public TLGen_ephemeral_WelcomeMessages deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_ephemeral_WelcomeMessages.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
        stream.writeInt64(hash);
    }
}
