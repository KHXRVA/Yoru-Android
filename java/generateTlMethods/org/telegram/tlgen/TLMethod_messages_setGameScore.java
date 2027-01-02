// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_setGameScore extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0x8ef8ecc0;

    private int flags;
    public boolean edit_message;
    public boolean force;
    public TLGen_InputPeer peer;
    public int id;
    public TLGen_InputUser user_id;
    public int score;

    @Override
    public String getName() {
        return "messages.setGameScore";
    }

    @Override
    public TLGen_Updates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Updates.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, edit_message);
        flags = setFlag(flags, FLAG_1, force);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
        stream.writeInt32(id);
        user_id.serializeToStream(stream);
        stream.writeInt32(score);
    }
}
