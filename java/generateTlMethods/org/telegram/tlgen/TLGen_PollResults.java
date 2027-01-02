// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

import java.util.ArrayList;

public abstract class TLGen_PollResults extends TLObject {
    public int flags;
    public boolean min;
    public boolean has_unread_votes;
    public boolean can_view_stats;
    public ArrayList<TLGen_PollAnswerVoters> results = new ArrayList<>();
    public int total_voters;
    public ArrayList<TLGen_Peer> recent_voters = new ArrayList<>();
    public String solution;
    public ArrayList<TLRPC.MessageEntity> solution_entities = new ArrayList<>();
    public TLRPC.MessageMedia solution_media;

    public static TLGen_PollResults TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("PollResults", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_PollResults fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_PollResults_pollResults.constructor:
                return new TLGen_PollResults_pollResults();
            case TLGen_PollResults_pollResults_layer223.constructor:
                return new TLGen_PollResults_pollResults_layer223();
            case TLGen_PollResults_pollResults_layer108.constructor:
                return new TLGen_PollResults_pollResults_layer108();
            case TLRPC.TL_pollResults_layer158.constructor:
                return new TLRPC.TL_pollResults_layer158();
            case TLRPC.TL_pollResults_layer131.constructor:
                return new TLRPC.TL_pollResults_layer131();
            case TLRPC.TL_pollResults_layer111.constructor:
                return new TLRPC.TL_pollResults_layer111();
        }
        return null;
    }
}
