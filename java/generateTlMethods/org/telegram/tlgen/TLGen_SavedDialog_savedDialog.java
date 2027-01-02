// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_SavedDialog_savedDialog extends TLGen_SavedDialog {
    public static final int constructor = 0xbd87cb6c;

    private int flags;

    @Override
    public String getName() {
        return "savedDialog";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        pinned = hasFlag(flags, FLAG_2);
        peer = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
        top_message = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_2, pinned);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
        stream.writeInt32(top_message);
    }
}
