// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_messages_getMessagesViews extends TLMethod<TLGen_messages_MessageViews> {
    public static final int constructor = 0x5784d3e1;

    public TLGen_InputPeer peer;
    public ArrayList<Integer> id = new ArrayList<>();
    public boolean increment;

    @Override
    public String getName() {
        return "messages.getMessagesViews";
    }

    @Override
    public TLGen_messages_MessageViews deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_MessageViews.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
        Vector.serializeInt(stream, id);
        stream.writeBool(increment);
    }
}
