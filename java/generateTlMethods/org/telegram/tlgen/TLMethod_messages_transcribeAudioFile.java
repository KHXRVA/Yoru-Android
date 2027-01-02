// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_transcribeAudioFile extends TLMethod<TLGen_messages_TranscribedAudio> {
    public static final int constructor = 0x72d2ef7;

    public TLGen_InputFile file;

    @Override
    public String getName() {
        return "messages.transcribeAudioFile";
    }

    @Override
    public TLGen_messages_TranscribedAudio deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_TranscribedAudio.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        file.serializeToStream(stream);
    }
}
