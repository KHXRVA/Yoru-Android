// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

public abstract class TLGen_Dialog extends TLObject {
    public int flags;
    public boolean pinned;
    public boolean unread_mark;
    public boolean view_forum_as_messages;
    public boolean spam;
    public TLGen_Peer peer;
    public int top_message;
    public int read_inbox_max_id;
    public int read_outbox_max_id;
    public int unread_count;
    public int unread_mentions_count;
    public int unread_reactions_count;
    public int unread_poll_votes_count;
    public TLGen_PeerNotifySettings notify_settings;
    public int pts;
    public TLGen_DraftMessage draft;
    public int folder_id;
    public int ttl_period;
    public long community_id;
    public int last_message_date;
    public long id;
    public int pinnedNum;
    public boolean isFolder;

    public static TLGen_Dialog TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("Dialog", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_Dialog fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_Dialog_dialog.constructor:
                return new TLGen_Dialog_dialog();
            case TLRPC.TL_dialog_layer223.constructor:
                return new TLRPC.TL_dialog_layer223();
            case TLRPC.TL_dialog_layer149.constructor:
                return new TLRPC.TL_dialog_layer149();
            case TLGen_Dialog_dialogCommunity.constructor:
                return new TLGen_Dialog_dialogCommunity();
            case TLGen_Dialog_dialogFolder.constructor:
                return new TLGen_Dialog_dialogFolder();
        }
        return null;
    }
}
