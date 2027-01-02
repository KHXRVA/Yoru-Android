// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_MessagePeerVote extends TLObject {
    public TLGen_Peer peer;
    public int date;

    public static TLGen_MessagePeerVote TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("MessagePeerVote", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_MessagePeerVote fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_MessagePeerVote_messagePeerVote.constructor:
                return new TLGen_MessagePeerVote_messagePeerVote();
            case TLGen_MessagePeerVote_messagePeerVoteInputOption.constructor:
                return new TLGen_MessagePeerVote_messagePeerVoteInputOption();
            case TLGen_MessagePeerVote_messagePeerVoteMultiple.constructor:
                return new TLGen_MessagePeerVote_messagePeerVoteMultiple();
        }
        return null;
    }
}
