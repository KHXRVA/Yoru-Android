// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updateGroupCall extends TLGen_Update {
    public static final int constructor = 0x9d2216e0;

    private int flags;
    public boolean live_story;
    public TLGen_Peer peer;
    public TLGen_GroupCall call;

    @Override
    public String getName() {
        return "updateGroupCall";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        live_story = hasFlag(flags, FLAG_2);
        if (hasFlag(flags, FLAG_1)) {
            peer = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        call = TLGen_GroupCall.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_2, live_story);
        flags = setFlag(flags, FLAG_1, peer != null);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_1)) {
            peer.serializeToStream(stream);
        }
        call.serializeToStream(stream);
    }
}
