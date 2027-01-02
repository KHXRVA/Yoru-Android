// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_reportReaction extends TLMethod<TLEnumObject<TLGen_Bool>> {
    public static final int constructor = 0x3f64c076;

    public TLGen_InputPeer peer;
    public int id;
    public TLGen_InputPeer reaction_peer;

    @Override
    public String getName() {
        return "messages.reportReaction";
    }

    @Override
    public TLEnumObject<TLGen_Bool> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLEnumObject.TLdeserialize(stream, constructor, exception, TLGen_Bool::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
        stream.writeInt32(id);
        reaction_peer.serializeToStream(stream);
    }
}
