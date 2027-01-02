// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_phone_deleteGroupCallParticipantMessages extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0x1dbfeca0;

    private int flags;
    public boolean report_spam;
    public TLGen_InputGroupCall call;
    public TLGen_InputPeer participant;

    @Override
    public String getName() {
        return "phone.deleteGroupCallParticipantMessages";
    }

    @Override
    public TLGen_Updates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Updates.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, report_spam);
        stream.writeInt32(flags);
        call.serializeToStream(stream);
        participant.serializeToStream(stream);
    }
}
