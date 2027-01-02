// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_messages_sendQuickReplyMessages extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0x6c750de1;

    public TLGen_InputPeer peer;
    public int shortcut_id;
    public ArrayList<Integer> id = new ArrayList<>();
    public ArrayList<Long> random_id = new ArrayList<>();

    @Override
    public String getName() {
        return "messages.sendQuickReplyMessages";
    }

    @Override
    public TLGen_Updates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Updates.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
        stream.writeInt32(shortcut_id);
        Vector.serializeInt(stream, id);
        Vector.serializeLong(stream, random_id);
    }
}
