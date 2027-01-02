// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_messages_getSavedDialogsByID extends TLMethod<TLGen_messages_SavedDialogs> {
    public static final int constructor = 0x6f6f9c96;

    private int flags;
    public TLGen_InputPeer parent_peer;
    public ArrayList<TLGen_InputPeer> ids = new ArrayList<>();

    @Override
    public String getName() {
        return "messages.getSavedDialogsByID";
    }

    @Override
    public TLGen_messages_SavedDialogs deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_SavedDialogs.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_1, parent_peer != null);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_1)) {
            parent_peer.serializeToStream(stream);
        }
        Vector.serialize(stream, ids);
    }
}
