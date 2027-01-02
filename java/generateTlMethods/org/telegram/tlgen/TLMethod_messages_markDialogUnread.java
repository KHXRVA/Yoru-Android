// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_markDialogUnread extends TLMethod<TLEnumObject<TLGen_Bool>> {
    public static final int constructor = 0x8c5006f8;

    private int flags;
    public boolean unread;
    public TLGen_InputPeer parent_peer;
    public TLGen_InputDialogPeer peer;

    @Override
    public String getName() {
        return "messages.markDialogUnread";
    }

    @Override
    public TLEnumObject<TLGen_Bool> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLEnumObject.TLdeserialize(stream, constructor, exception, TLGen_Bool::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, unread);
        flags = setFlag(flags, FLAG_1, parent_peer != null);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_1)) {
            parent_peer.serializeToStream(stream);
        }
        peer.serializeToStream(stream);
    }
}
