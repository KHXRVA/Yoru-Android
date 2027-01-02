// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_Update_updateDeleteScheduledMessages extends TLGen_Update {
    public static final int constructor = 0xf2a71983;

    private int flags;
    public TLGen_Peer peer;
    public ArrayList<Integer> messages = new ArrayList<>();
    public ArrayList<Integer> sent_messages = new ArrayList<>();

    @Override
    public String getName() {
        return "updateDeleteScheduledMessages";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        peer = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
        messages = Vector.deserializeInt(stream, exception);
        if (hasFlag(flags, FLAG_0)) {
            sent_messages = Vector.deserializeInt(stream, exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
        Vector.serializeInt(stream, messages);
        if (hasFlag(flags, FLAG_0)) {
            Vector.serializeInt(stream, sent_messages);
        }
    }
}
