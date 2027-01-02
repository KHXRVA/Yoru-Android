// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

public final class TLMethod_chatlists_getLeaveChatlistSuggestions extends TLMethod<Vector<TLGen_Peer>> {
    public static final int constructor = 0xfdbcd714;

    public TLGen_InputChatlist chatlist;

    @Override
    public String getName() {
        return "chatlists.getLeaveChatlistSuggestions";
    }

    @Override
    public Vector<TLGen_Peer> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return Vector.TLDeserialize(stream, constructor, exception, TLGen_Peer::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        chatlist.serializeToStream(stream);
    }
}
