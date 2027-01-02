// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_getGameHighScores extends TLMethod<TLGen_messages_HighScores> {
    public static final int constructor = 0xe822649d;

    public TLGen_InputPeer peer;
    public int id;
    public TLGen_InputUser user_id;

    @Override
    public String getName() {
        return "messages.getGameHighScores";
    }

    @Override
    public TLGen_messages_HighScores deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_HighScores.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
        stream.writeInt32(id);
        user_id.serializeToStream(stream);
    }
}
