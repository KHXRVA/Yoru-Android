// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_ephemeral_deleteMessage extends TLMethod<TLEnumObject<TLGen_Bool>> {
    public static final int constructor = 0x92f6e797;

    private int flags;
    public TLGen_InputPeer peer;
    public TLGen_InputUser receiver_id;
    public int id;

    @Override
    public String getName() {
        return "ephemeral.deleteMessage";
    }

    @Override
    public TLEnumObject<TLGen_Bool> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLEnumObject.TLdeserialize(stream, constructor, exception, TLGen_Bool::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, peer != null);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_0)) {
            peer.serializeToStream(stream);
        }
        receiver_id.serializeToStream(stream);
        stream.writeInt32(id);
    }
}
