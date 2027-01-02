// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_ephemeral_getCallbackAnswer extends TLMethod<TLGen_messages_BotCallbackAnswer> {
    public static final int constructor = 0x3fa464c8;

    private int flags;
    public TLGen_InputPeer peer;
    public int id;
    public byte[] data;

    @Override
    public String getName() {
        return "ephemeral.getCallbackAnswer";
    }

    @Override
    public TLGen_messages_BotCallbackAnswer deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_BotCallbackAnswer.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_1, data != null);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
        stream.writeInt32(id);
        if (hasFlag(flags, FLAG_1)) {
            stream.writeByteArray(data);
        }
    }
}
