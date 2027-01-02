// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_transcribeAudio extends TLMethod<TLGen_messages_TranscribedAudio> {
    public static final int constructor = 0x269e9a49;

    public TLGen_InputPeer peer;
    public int msg_id;

    @Override
    public String getName() {
        return "messages.transcribeAudio";
    }

    @Override
    public TLGen_messages_TranscribedAudio deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_TranscribedAudio.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
        stream.writeInt32(msg_id);
    }
}
