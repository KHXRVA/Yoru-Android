// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_InputSavedStarGift_inputSavedStarGiftChat extends TLGen_InputSavedStarGift {
    public static final int constructor = 0xf101aa7f;

    public TLGen_InputPeer peer;
    public long saved_id;

    @Override
    public String getName() {
        return "inputSavedStarGiftChat";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        peer = TLGen_InputPeer.TLdeserialize(stream, stream.readInt32(exception), exception);
        saved_id = stream.readInt64(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
        stream.writeInt64(saved_id);
    }
}
