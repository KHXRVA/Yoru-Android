// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

import java.util.ArrayList;

public abstract class TLGen_Updates extends TLObject {
    public ArrayList<TLGen_Update> updates = new ArrayList<>();
    public ArrayList<TLGen_User> users = new ArrayList<>();
    public ArrayList<TLGen_Chat> chats = new ArrayList<>();
    public int date;
    public int seq;
    public int flags;
    public boolean out;
    public boolean mentioned;
    public boolean media_unread;
    public boolean silent;
    public int id;
    public long user_id;
    public String message;
    public int pts;
    public int pts_count;
    public TLGen_MessageFwdHeader fwd_from;
    public long via_bot_id;
    public TLRPC.MessageReplyHeader reply_to;
    public ArrayList<TLRPC.MessageEntity> entities = new ArrayList<>();
    public TLGen_Update update;
    public long from_id;
    public long chat_id;
    public int seq_start;
    public int ttl_period;

    public static TLGen_Updates TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("Updates", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_Updates fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_Updates_updateShort.constructor:
                return new TLGen_Updates_updateShort();
            case TLGen_Updates_updateShortChatMessage.constructor:
                return new TLGen_Updates_updateShortChatMessage();
            case TLGen_Updates_updateShortMessage.constructor:
                return new TLGen_Updates_updateShortMessage();
            case TLGen_Updates_updateShortSentMessage.constructor:
                return new TLGen_Updates_updateShortSentMessage();
            case TLGen_Updates_updates.constructor:
                return new TLGen_Updates_updates();
            case TLGen_Updates_updatesCombined.constructor:
                return new TLGen_Updates_updatesCombined();
            case TLGen_Updates_updatesTooLong.constructor:
                return new TLGen_Updates_updatesTooLong();
        }
        return null;
    }
}
