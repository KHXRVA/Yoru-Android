// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_SavedDialog extends TLObject {
    public boolean pinned;
    public TLGen_Peer peer;
    public int top_message;
    public int read_inbox_max_id;
    public int read_outbox_max_id;
    public int unread_count;
    public int unread_reactions_count;

    public static TLGen_SavedDialog TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("SavedDialog", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_SavedDialog fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_SavedDialog_monoForumDialog.constructor:
                return new TLGen_SavedDialog_monoForumDialog();
            case TLGen_SavedDialog_savedDialog.constructor:
                return new TLGen_SavedDialog_savedDialog();
        }
        return null;
    }
}
