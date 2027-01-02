// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_getWidgetPublicData extends TLMethod<TLGen_messages_WidgetPublicData> {
    public static final int constructor = 0x6fc53181;

    public TLGen_InputPeer peer;
    public int msg_id;
    public long hash;

    @Override
    public String getName() {
        return "messages.getWidgetPublicData";
    }

    @Override
    public TLGen_messages_WidgetPublicData deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_WidgetPublicData.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
        stream.writeInt32(msg_id);
        stream.writeInt64(hash);
    }
}
