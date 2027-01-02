// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_readSavedHistory extends TLMethod<TLEnumObject<TLGen_Bool>> {
    public static final int constructor = 0xba4a3b5b;

    public TLGen_InputPeer parent_peer;
    public TLGen_InputPeer peer;
    public int max_id;

    @Override
    public String getName() {
        return "messages.readSavedHistory";
    }

    @Override
    public TLEnumObject<TLGen_Bool> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLEnumObject.TLdeserialize(stream, constructor, exception, TLGen_Bool::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        parent_peer.serializeToStream(stream);
        peer.serializeToStream(stream);
        stream.writeInt32(max_id);
    }
}
