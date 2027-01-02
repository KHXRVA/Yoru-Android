// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_ephemeral_sendMessage extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0xf3d2c453;

    private int flags;
    public boolean invert_media;
    public boolean welcome;
    public boolean anchor;
    public boolean noforwards;
    public boolean transcribed;
    public TLGen_InputPeer peer;
    public TLGen_InputUser receiver_id;
    public long query_id;
    public String message;
    public ArrayList<TLGen_TranscriptionTimestamp> transcription_timestamps;
    public ArrayList<TLRPC.MessageEntity> entities;
    public TLRPC.InputMedia media;
    public TLRPC.ReplyMarkup reply_markup;
    public TLGen_InputRichMessage rich_message;
    public long random_id;
    public TLGen_InputReplyTo reply_to;

    @Override
    public String getName() {
        return "ephemeral.sendMessage";
    }

    @Override
    public TLGen_Updates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Updates.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_6, invert_media);
        flags = setFlag(flags, FLAG_7, welcome);
        flags = setFlag(flags, FLAG_9, anchor);
        flags = setFlag(flags, FLAG_10, noforwards);
        flags = setFlag(flags, FLAG_11, transcribed);
        flags = setFlag(flags, FLAG_8, peer != null);
        flags = setFlag(flags, FLAG_12, transcription_timestamps != null);
        flags = setFlag(flags, FLAG_1, entities != null);
        flags = setFlag(flags, FLAG_2, media != null);
        flags = setFlag(flags, FLAG_3, reply_markup != null);
        flags = setFlag(flags, FLAG_4, rich_message != null);
        flags = setFlag(flags, FLAG_5, reply_to != null);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_8)) {
            peer.serializeToStream(stream);
        }
        receiver_id.serializeToStream(stream);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt64(query_id);
        }
        stream.writeString(message);
        if (hasFlag(flags, FLAG_12)) {
            Vector.serialize(stream, transcription_timestamps);
        }
        if (hasFlag(flags, FLAG_1)) {
            Vector.serialize(stream, entities);
        }
        if (hasFlag(flags, FLAG_2)) {
            media.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_3)) {
            reply_markup.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_4)) {
            rich_message.serializeToStream(stream);
        }
        stream.writeInt64(random_id);
        if (hasFlag(flags, FLAG_5)) {
            reply_to.serializeToStream(stream);
        }
    }
}
