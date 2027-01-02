// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_phone_inviteConferenceCallParticipant extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0xbcf22685;

    private int flags;
    public boolean video;
    public TLGen_InputGroupCall call;
    public TLGen_InputUser user_id;

    @Override
    public String getName() {
        return "phone.inviteConferenceCallParticipant";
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
        call.serializeToStream(stream);
        user_id.serializeToStream(stream);
    }
}
