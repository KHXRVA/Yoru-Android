// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

public abstract class TLGen_MessagePeerReaction extends TLObject {
    public int flags;
    public boolean big;
    public boolean unread;
    public boolean my;
    public TLGen_Peer peer_id;
    public int date;
    public TLRPC.Reaction reaction;
    public boolean dateIsSeen;

    public static TLGen_MessagePeerReaction TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("MessagePeerReaction", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_MessagePeerReaction fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_MessagePeerReaction_messagePeerReaction.constructor:
                return new TLGen_MessagePeerReaction_messagePeerReaction();
            case TLRPC.TL_messagePeerReaction_layer154.constructor:
                return new TLRPC.TL_messagePeerReaction_layer154();
            case TLRPC.TL_messagePeerReaction_layer144.constructor:
                return new TLRPC.TL_messagePeerReaction_layer144();
            case TLRPC.TL_messagePeerReaction_layer137.constructor:
                return new TLRPC.TL_messagePeerReaction_layer137();
        }
        return null;
    }
}
