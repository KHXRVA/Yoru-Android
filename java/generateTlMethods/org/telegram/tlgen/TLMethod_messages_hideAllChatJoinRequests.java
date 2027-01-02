// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_hideAllChatJoinRequests extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0xe085f4ea;

    private int flags;
    public boolean approved;
    public TLGen_InputPeer peer;
    public String link;

    @Override
    public String getName() {
        return "messages.hideAllChatJoinRequests";
    }

    @Override
    public TLGen_Updates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Updates.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, approved);
        flags = setFlag(flags, FLAG_1, link != null);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
        if (hasFlag(flags, FLAG_1)) {
            stream.writeString(link);
        }
    }
}
