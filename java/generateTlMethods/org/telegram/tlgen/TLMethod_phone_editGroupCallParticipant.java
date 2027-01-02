// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_phone_editGroupCallParticipant extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0xa5273abf;

    public int flags;
    public TLGen_InputGroupCall call;
    public TLGen_InputPeer participant;
    public boolean muted;
    public int volume;
    public boolean raise_hand;
    public boolean video_stopped;
    public boolean video_paused;
    public boolean presentation_paused;

    @Override
    public String getName() {
        return "phone.editGroupCallParticipant";
    }

    @Override
    public TLGen_Updates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Updates.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        call.serializeToStream(stream);
        participant.serializeToStream(stream);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeBool(muted);
        }
        if (hasFlag(flags, FLAG_1)) {
            stream.writeInt32(volume);
        }
        if (hasFlag(flags, FLAG_2)) {
            stream.writeBool(raise_hand);
        }
        if (hasFlag(flags, FLAG_3)) {
            stream.writeBool(video_stopped);
        }
        if (hasFlag(flags, FLAG_4)) {
            stream.writeBool(video_paused);
        }
        if (hasFlag(flags, FLAG_5)) {
            stream.writeBool(presentation_paused);
        }
    }
}
