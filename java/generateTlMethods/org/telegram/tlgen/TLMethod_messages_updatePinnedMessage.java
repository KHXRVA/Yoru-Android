// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_updatePinnedMessage extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0xd2aaf7ec;

    private int flags;
    public boolean silent;
    public boolean unpin;
    public boolean pm_oneside;
    public TLGen_InputPeer peer;
    public int id;

    @Override
    public String getName() {
        return "messages.updatePinnedMessage";
    }

    @Override
    public TLGen_Updates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Updates.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, silent);
        flags = setFlag(flags, FLAG_1, unpin);
        flags = setFlag(flags, FLAG_2, pm_oneside);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
        stream.writeInt32(id);
    }
}
