// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_setTyping extends TLMethod<TLEnumObject<TLGen_Bool>> {
    public static final int constructor = 0x58943ee2;

    public int flags;
    public TLGen_InputPeer peer;
    public int top_msg_id;
    public TLGen_SendMessageAction action;

    @Override
    public String getName() {
        return "messages.setTyping";
    }

    @Override
    public TLEnumObject<TLGen_Bool> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLEnumObject.TLdeserialize(stream, constructor, exception, TLGen_Bool::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt32(top_msg_id);
        }
        action.serializeToStream(stream);
    }
}
