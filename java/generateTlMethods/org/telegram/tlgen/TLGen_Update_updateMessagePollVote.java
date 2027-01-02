// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_Update_updateMessagePollVote extends TLGen_Update {
    public static final int constructor = 0x7699f014;

    public long poll_id;
    public TLGen_Peer peer;
    public ArrayList<byte[]> options = new ArrayList<>();
    public ArrayList<Integer> positions = new ArrayList<>();
    public int qts;

    @Override
    public String getName() {
        return "updateMessagePollVote";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        poll_id = stream.readInt64(exception);
        peer = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
        options = Vector.deserializeByteArray(stream, exception);
        positions = Vector.deserializeInt(stream, exception);
        qts = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(poll_id);
        peer.serializeToStream(stream);
        Vector.serializeByteArray(stream, options);
        Vector.serializeInt(stream, positions);
        stream.writeInt32(qts);
    }
}
