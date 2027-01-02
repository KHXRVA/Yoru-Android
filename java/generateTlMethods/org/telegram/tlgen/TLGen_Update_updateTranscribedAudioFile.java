// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_Update_updateTranscribedAudioFile extends TLGen_Update {
    public static final int constructor = 0xc989bb31;

    private int flags;
    public boolean pending;
    public long transcription_id;
    public String text;
    public ArrayList<TLGen_TranscriptionTimestamp> timestamps;

    @Override
    public String getName() {
        return "updateTranscribedAudioFile";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        pending = hasFlag(flags, FLAG_0);
        transcription_id = stream.readInt64(exception);
        text = stream.readString(exception);
        if (hasFlag(flags, FLAG_1)) {
            timestamps = Vector.deserialize(stream, TLGen_TranscriptionTimestamp::TLdeserialize, exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, pending);
        flags = setFlag(flags, FLAG_1, timestamps != null);
        stream.writeInt32(flags);
        stream.writeInt64(transcription_id);
        stream.writeString(text);
        if (hasFlag(flags, FLAG_1)) {
            Vector.serialize(stream, timestamps);
        }
    }
}
