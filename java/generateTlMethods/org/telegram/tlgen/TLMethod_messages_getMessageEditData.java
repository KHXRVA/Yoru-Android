// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_getMessageEditData extends TLMethod<TLGen_messages_MessageEditData> {
    public static final int constructor = 0xfda68d36;

    public TLGen_InputPeer peer;
    public int id;

    @Override
    public String getName() {
        return "messages.getMessageEditData";
    }

    @Override
    public TLGen_messages_MessageEditData deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_MessageEditData.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
        stream.writeInt32(id);
    }
}
