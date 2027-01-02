// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_GroupCallParticipantVideo extends TLObject {
    public static final int constructor = 0x67753ac8;

    public int flags;
    public boolean paused;
    public String endpoint;
    public ArrayList<TLGen_GroupCallParticipantVideoSourceGroup> source_groups = new ArrayList<>();
    public int audio_source;

    public static TLGen_GroupCallParticipantVideo TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_GroupCallParticipantVideo result = TLGen_GroupCallParticipantVideo.constructor != constructor ? null : new TLGen_GroupCallParticipantVideo();
        return TLdeserialize("groupCallParticipantVideo", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "groupCallParticipantVideo";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        paused = hasFlag(flags, FLAG_0);
        endpoint = stream.readString(exception);
        source_groups = Vector.deserialize(stream, TLGen_GroupCallParticipantVideoSourceGroup::TLdeserialize, exception);
        if (hasFlag(flags, FLAG_1)) {
            audio_source = stream.readInt32(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, paused);
        stream.writeInt32(flags);
        stream.writeString(endpoint);
        Vector.serialize(stream, source_groups);
        if (hasFlag(flags, FLAG_1)) {
            stream.writeInt32(audio_source);
        }
    }
}
