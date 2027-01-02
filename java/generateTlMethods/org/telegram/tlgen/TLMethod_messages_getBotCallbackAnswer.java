// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_getBotCallbackAnswer extends TLMethod<TLGen_messages_BotCallbackAnswer> {
    public static final int constructor = 0x9342ca07;

    private int flags;
    public boolean game;
    public TLGen_InputPeer peer;
    public int msg_id;
    public byte[] data;
    public TLGen_InputCheckPasswordSRP password;

    @Override
    public String getName() {
        return "messages.getBotCallbackAnswer";
    }

    @Override
    public TLGen_messages_BotCallbackAnswer deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_BotCallbackAnswer.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_1, game);
        flags = setFlag(flags, FLAG_0, data != null);
        flags = setFlag(flags, FLAG_2, password != null);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
        stream.writeInt32(msg_id);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeByteArray(data);
        }
        if (hasFlag(flags, FLAG_2)) {
            password.serializeToStream(stream);
        }
    }
}
