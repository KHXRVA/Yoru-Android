// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_ephemeral;

import java.util.ArrayList;

public abstract class TLGen_EphemeralMessage extends TLObject {
    public int flags;
    public boolean out;
    public boolean welcome;
    public boolean invert_media;
    public boolean noforwards;
    public boolean transcribed;
    public int id;
    public TLGen_Peer from_id;
    public TLGen_Peer peer_id;
    public long receiver_id;
    public int top_msg_id;
    public int date;
    public String message;
    public ArrayList<TLGen_TranscriptionTimestamp> transcription_timestamps;
    public ArrayList<TLRPC.MessageEntity> entities;
    public TLRPC.MessageMedia media;
    public TLRPC.ReplyMarkup reply_markup;
    public TLRPC.MessageReplyHeader reply_to;
    public TLGen_RichMessage rich_message;
    public long chat_instance;
    public int anchor_msg_id;
    public long via_bot_id;

    public static TLGen_EphemeralMessage TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("EphemeralMessage", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_EphemeralMessage fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_EphemeralMessage_ephemeralMessage.constructor:
                return new TLGen_EphemeralMessage_ephemeralMessage();
            case TLGen_EphemeralMessage_ephemeralMessage_layer238.constructor:
                return new TLGen_EphemeralMessage_ephemeralMessage_layer238();
            case TLGen_EphemeralMessage_ephemeralMessage_layer228.constructor:
                return new TLGen_EphemeralMessage_ephemeralMessage_layer228();
            case TL_ephemeral.TL_ephemeralMessage_layer229_old.constructor:
                return new TL_ephemeral.TL_ephemeralMessage_layer229_old();
        }
        return null;
    }
}
