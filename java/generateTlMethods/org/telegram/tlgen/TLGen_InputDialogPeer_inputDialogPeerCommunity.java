// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_InputDialogPeer_inputDialogPeerCommunity extends TLGen_InputDialogPeer {
    public static final int constructor = 0x69ef72c4;

    public TLGen_InputChannel community;

    @Override
    public String getName() {
        return "inputDialogPeerCommunity";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        community = TLGen_InputChannel.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        community.serializeToStream(stream);
    }
}
