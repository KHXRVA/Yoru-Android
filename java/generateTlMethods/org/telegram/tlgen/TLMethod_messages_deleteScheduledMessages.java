// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_messages_deleteScheduledMessages extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0x59ae2b16;

    public TLGen_InputPeer peer;
    public ArrayList<Integer> id = new ArrayList<>();

    public static TLMethod_messages_deleteScheduledMessages TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLMethod_messages_deleteScheduledMessages result = TLMethod_messages_deleteScheduledMessages.constructor != constructor ? null : new TLMethod_messages_deleteScheduledMessages();
        return TLdeserialize("messages.deleteScheduledMessages", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "messages.deleteScheduledMessages";
    }

    @Override
    public TLGen_Updates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Updates.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        peer = TLGen_InputPeer.TLdeserialize(stream, stream.readInt32(exception), exception);
        id = Vector.deserializeInt(stream, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
        Vector.serializeInt(stream, id);
    }
}
