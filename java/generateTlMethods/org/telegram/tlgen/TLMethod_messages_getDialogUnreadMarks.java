// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

public final class TLMethod_messages_getDialogUnreadMarks extends TLMethod<Vector<TLGen_DialogPeer>> {
    public static final int constructor = 0x21202222;

    private int flags;
    public TLGen_InputPeer parent_peer;

    @Override
    public String getName() {
        return "messages.getDialogUnreadMarks";
    }

    @Override
    public Vector<TLGen_DialogPeer> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return Vector.TLDeserialize(stream, constructor, exception, TLGen_DialogPeer::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, parent_peer != null);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_0)) {
            parent_peer.serializeToStream(stream);
        }
    }
}
