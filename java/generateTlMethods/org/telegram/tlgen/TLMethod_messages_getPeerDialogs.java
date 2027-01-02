// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_messages_getPeerDialogs extends TLMethod<TLGen_messages_PeerDialogs> {
    public static final int constructor = 0xe470bcfd;

    public ArrayList<TLGen_InputDialogPeer> peers = new ArrayList<>();

    @Override
    public String getName() {
        return "messages.getPeerDialogs";
    }

    @Override
    public TLGen_messages_PeerDialogs deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_PeerDialogs.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        Vector.serialize(stream, peers);
    }
}
