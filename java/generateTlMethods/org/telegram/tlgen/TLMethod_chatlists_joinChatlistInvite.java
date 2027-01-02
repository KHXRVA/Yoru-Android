// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_chatlists_joinChatlistInvite extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0xa6b1e39a;

    public String slug;
    public ArrayList<TLGen_InputPeer> peers = new ArrayList<>();

    @Override
    public String getName() {
        return "chatlists.joinChatlistInvite";
    }

    @Override
    public TLGen_Updates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Updates.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(slug);
        Vector.serialize(stream, peers);
    }
}
