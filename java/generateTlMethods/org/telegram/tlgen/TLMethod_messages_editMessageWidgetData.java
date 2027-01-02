// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_editMessageWidgetData extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0xf624bc1e;

    private int flags;
    public TLGen_InputPeer peer;
    public int id;
    public String public_data;
    public String chat_data;

    @Override
    public String getName() {
        return "messages.editMessageWidgetData";
    }

    @Override
    public TLGen_Updates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Updates.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, public_data != null);
        flags = setFlag(flags, FLAG_1, chat_data != null);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
        stream.writeInt32(id);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(public_data);
        }
        if (hasFlag(flags, FLAG_1)) {
            stream.writeString(chat_data);
        }
    }
}
