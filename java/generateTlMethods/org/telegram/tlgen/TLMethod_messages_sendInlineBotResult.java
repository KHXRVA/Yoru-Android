// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_sendInlineBotResult extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0xc0cf7646;

    public int flags;
    public boolean silent;
    public boolean background;
    public boolean clear_draft;
    public boolean hide_via;
    public TLGen_InputPeer peer;
    public TLGen_InputReplyTo reply_to;
    public long random_id;
    public long query_id;
    public String id;
    public int schedule_date;
    public TLGen_InputPeer send_as;
    public TLGen_InputQuickReplyShortcut quick_reply_shortcut;
    public long allow_paid_stars;

    @Override
    public String getName() {
        return "messages.sendInlineBotResult";
    }

    @Override
    public TLGen_Updates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Updates.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_5, silent);
        flags = setFlag(flags, FLAG_6, background);
        flags = setFlag(flags, FLAG_7, clear_draft);
        flags = setFlag(flags, FLAG_11, hide_via);
        flags = setFlag(flags, FLAG_0, reply_to != null);
        flags = setFlag(flags, FLAG_17, quick_reply_shortcut != null);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
        if (hasFlag(flags, FLAG_0)) {
            reply_to.serializeToStream(stream);
        }
        stream.writeInt64(random_id);
        stream.writeInt64(query_id);
        stream.writeString(id);
        if (hasFlag(flags, FLAG_10)) {
            stream.writeInt32(schedule_date);
        }
        if (hasFlag(flags, FLAG_13)) {
            send_as.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_17)) {
            quick_reply_shortcut.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_21)) {
            stream.writeInt64(allow_paid_stars);
        }
    }
}
