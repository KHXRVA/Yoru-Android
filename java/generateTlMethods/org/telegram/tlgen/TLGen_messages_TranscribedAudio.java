// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_messages_TranscribedAudio extends TLObject {
    public static final int constructor = 0x1f38da69;

    public int flags;
    public boolean pending;
    public long transcription_id;
    public String text;
    public int trial_remains_num;
    public int trial_remains_until_date;
    public ArrayList<TLGen_TranscriptionTimestamp> timestamps;

    public static TLGen_messages_TranscribedAudio TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_messages_TranscribedAudio result = TLGen_messages_TranscribedAudio.constructor != constructor ? null : new TLGen_messages_TranscribedAudio();
        return TLdeserialize("messages.transcribedAudio", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "messages.transcribedAudio";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        pending = hasFlag(flags, FLAG_0);
        transcription_id = stream.readInt64(exception);
        text = stream.readString(exception);
        if (hasFlag(flags, FLAG_1)) {
            trial_remains_num = stream.readInt32(exception);
            trial_remains_until_date = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_2)) {
            timestamps = Vector.deserialize(stream, TLGen_TranscriptionTimestamp::TLdeserialize, exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, pending);
        flags = setFlag(flags, FLAG_2, timestamps != null);
        stream.writeInt32(flags);
        stream.writeInt64(transcription_id);
        stream.writeString(text);
        if (hasFlag(flags, FLAG_1)) {
            stream.writeInt32(trial_remains_num);
            stream.writeInt32(trial_remains_until_date);
        }
        if (hasFlag(flags, FLAG_2)) {
            Vector.serialize(stream, timestamps);
        }
    }
}
