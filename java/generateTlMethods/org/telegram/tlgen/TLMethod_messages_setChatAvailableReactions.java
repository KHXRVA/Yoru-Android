// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_setChatAvailableReactions extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0x864b2581;

    public int flags;
    public TLGen_InputPeer peer;
    public TLGen_ChatReactions available_reactions;
    public int reactions_limit;
    public boolean paid_enabled;

    @Override
    public String getName() {
        return "messages.setChatAvailableReactions";
    }

    @Override
    public TLGen_Updates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Updates.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
        available_reactions.serializeToStream(stream);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt32(reactions_limit);
        }
        if (hasFlag(flags, FLAG_1)) {
            stream.writeBool(paid_enabled);
        }
    }
}
