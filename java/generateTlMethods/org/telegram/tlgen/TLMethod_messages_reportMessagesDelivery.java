// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_messages_reportMessagesDelivery extends TLMethod<TLEnumObject<TLGen_Bool>> {
    public static final int constructor = 0x5a6d7395;

    private int flags;
    public boolean push;
    public TLGen_InputPeer peer;
    public ArrayList<Integer> id = new ArrayList<>();

    @Override
    public String getName() {
        return "messages.reportMessagesDelivery";
    }

    @Override
    public TLEnumObject<TLGen_Bool> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLEnumObject.TLdeserialize(stream, constructor, exception, TLGen_Bool::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, push);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
        Vector.serializeInt(stream, id);
    }
}
