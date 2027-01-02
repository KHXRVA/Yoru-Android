// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_prolongWebView extends TLMethod<TLEnumObject<TLGen_Bool>> {
    public static final int constructor = 0xb0d81a83;

    private int flags;
    public boolean silent;
    public TLGen_InputPeer peer;
    public TLGen_InputUser bot;
    public long query_id;
    public TLGen_InputReplyTo reply_to;
    public TLGen_InputPeer send_as;

    @Override
    public String getName() {
        return "messages.prolongWebView";
    }

    @Override
    public TLEnumObject<TLGen_Bool> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLEnumObject.TLdeserialize(stream, constructor, exception, TLGen_Bool::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_5, silent);
        flags = setFlag(flags, FLAG_0, reply_to != null);
        flags = setFlag(flags, FLAG_13, send_as != null);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
        bot.serializeToStream(stream);
        stream.writeInt64(query_id);
        if (hasFlag(flags, FLAG_0)) {
            reply_to.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_13)) {
            send_as.serializeToStream(stream);
        }
    }
}
