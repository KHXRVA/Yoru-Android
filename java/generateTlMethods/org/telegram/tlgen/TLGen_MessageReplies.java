// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

import java.util.ArrayList;

public abstract class TLGen_MessageReplies extends TLObject {
    public int flags;
    public boolean comments;
    public int replies;
    public int replies_pts;
    public ArrayList<TLGen_Peer> recent_repliers = new ArrayList<>();
    public long channel_id;
    public int max_id;
    public int read_max_id;

    public static TLGen_MessageReplies TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("MessageReplies", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_MessageReplies fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_MessageReplies_messageReplies.constructor:
                return new TLGen_MessageReplies_messageReplies();
            case TLGen_MessageReplies_messageReplies_layer132.constructor:
                return new TLGen_MessageReplies_messageReplies_layer132();
        }
        return null;
    }
}
