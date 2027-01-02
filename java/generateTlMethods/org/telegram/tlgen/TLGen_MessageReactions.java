// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

import java.util.ArrayList;

public abstract class TLGen_MessageReactions extends TLObject {
    public int flags;
    public boolean min;
    public boolean can_see_list;
    public boolean reactions_as_tags;
    public ArrayList<TLRPC.ReactionCount> results = new ArrayList<>();
    public ArrayList<TLGen_MessagePeerReaction> recent_reactions = new ArrayList<>();
    public ArrayList<TLGen_MessageReactor> top_reactors = new ArrayList<>();

    public static TLGen_MessageReactions TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("MessageReactions", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_MessageReactions fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_MessageReactions_messageReactions.constructor:
                return new TLGen_MessageReactions_messageReactions();
            case TLGen_MessageReactions_messageReactions_layer185.constructor:
                return new TLGen_MessageReactions_messageReactions_layer185();
            case TLRPC.TL_messageReactionsOld.constructor:
                return new TLRPC.TL_messageReactionsOld();
            case TLRPC.TL_messageReactions_layer137.constructor:
                return new TLRPC.TL_messageReactions_layer137();
        }
        return null;
    }
}
