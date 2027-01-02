// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_messages_sendMultiMedia extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0x1bf89d74;

    public int flags;
    public boolean silent;
    public boolean background;
    public boolean clear_draft;
    public boolean noforwards;
    public boolean update_stickersets_order;
    public boolean invert_media;
    public boolean allow_paid_floodskip;
    public TLGen_InputPeer peer;
    public TLGen_InputReplyTo reply_to;
    public ArrayList<TLGen_InputSingleMedia> multi_media = new ArrayList<>();
    public int schedule_date;
    public TLGen_InputPeer send_as;
    public TLGen_InputQuickReplyShortcut quick_reply_shortcut;
    public long effect;
    public long allow_paid_stars;

    @Override
    public String getName() {
        return "messages.sendMultiMedia";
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
        flags = setFlag(flags, FLAG_14, noforwards);
        flags = setFlag(flags, FLAG_15, update_stickersets_order);
        flags = setFlag(flags, FLAG_16, invert_media);
        flags = setFlag(flags, FLAG_19, allow_paid_floodskip);
        flags = setFlag(flags, FLAG_0, reply_to != null);
        flags = setFlag(flags, FLAG_13, send_as != null);
        flags = setFlag(flags, FLAG_17, quick_reply_shortcut != null);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
        if (hasFlag(flags, FLAG_0)) {
            reply_to.serializeToStream(stream);
        }
        Vector.serialize(stream, multi_media);
        if (hasFlag(flags, FLAG_10)) {
            stream.writeInt32(schedule_date);
        }
        if (hasFlag(flags, FLAG_13)) {
            send_as.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_17)) {
            quick_reply_shortcut.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_18)) {
            stream.writeInt64(effect);
        }
        if (hasFlag(flags, FLAG_21)) {
            stream.writeInt64(allow_paid_stars);
        }
    }
}
