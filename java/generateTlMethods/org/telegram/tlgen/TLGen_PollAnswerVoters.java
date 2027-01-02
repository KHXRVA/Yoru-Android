// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

import java.util.ArrayList;

public abstract class TLGen_PollAnswerVoters extends TLObject {
    public int flags;
    public boolean chosen;
    public boolean correct;
    public byte[] option;
    public int voters;
    public ArrayList<TLGen_Peer> recent_voters;

    public static TLGen_PollAnswerVoters TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("PollAnswerVoters", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_PollAnswerVoters fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_PollAnswerVoters_pollAnswerVoters.constructor:
                return new TLGen_PollAnswerVoters_pollAnswerVoters();
            case TLRPC.TL_pollAnswerVoters_layer223.constructor:
                return new TLRPC.TL_pollAnswerVoters_layer223();
        }
        return null;
    }
}
