// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

import java.util.ArrayList;

public abstract class TLGen_Poll extends TLObject {
    public long id;
    public int flags;
    public boolean closed;
    public boolean public_voters;
    public boolean multiple_choice;
    public boolean quiz;
    public boolean open_answers;
    public boolean revoting_disabled;
    public boolean shuffle_answers;
    public boolean hide_results_until_close;
    public boolean creator;
    public boolean subscribers_only;
    public TLRPC.TL_textWithEntities question = new TLRPC.TL_textWithEntities();
    public ArrayList<TLRPC.PollAnswer> answers = new ArrayList<>();
    public int close_period;
    public int close_date;
    public ArrayList<String> countries_iso2 = new ArrayList<>();
    public long hash;
    public String translatedQuestion;
    public ArrayList<TLRPC.PollAnswer> shuffled_answers;

    public static TLGen_Poll TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("Poll", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_Poll fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_Poll_poll.constructor:
                return new TLGen_Poll_poll();
            case TLGen_Poll_poll_layer224.constructor:
                return new TLGen_Poll_poll_layer224();
            case TLRPC.TL_poll_layer223.constructor:
                return new TLRPC.TL_poll_layer223();
            case TLRPC.TL_poll_layer178.constructor:
                return new TLRPC.TL_poll_layer178();
            case TLRPC.TL_poll_layer111.constructor:
                return new TLRPC.TL_poll_layer111();
            case TLRPC.TL_poll_toDelete.constructor:
                return new TLRPC.TL_poll_toDelete();
        }
        return null;
    }
}
