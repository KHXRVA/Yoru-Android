// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

import java.util.ArrayList;

public abstract class TLGen_ChatParticipants extends TLObject {
    public long chat_id;
    public TLRPC.ChatParticipant self_participant;
    public ArrayList<TLRPC.ChatParticipant> participants = new ArrayList<>();
    public int version;
    public long admin_id;

    public static TLGen_ChatParticipants TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("ChatParticipants", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_ChatParticipants fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_ChatParticipants_chatParticipants.constructor:
                return new TLGen_ChatParticipants_chatParticipants();
            case TLGen_ChatParticipants_chatParticipants_layer132.constructor:
                return new TLGen_ChatParticipants_chatParticipants_layer132();
            case TLRPC.TL_chatParticipants_old.constructor:
                return new TLRPC.TL_chatParticipants_old();
            case TLGen_ChatParticipants_chatParticipantsForbidden.constructor:
                return new TLGen_ChatParticipants_chatParticipantsForbidden();
            case TLGen_ChatParticipants_chatParticipantsForbidden_layer132.constructor:
                return new TLGen_ChatParticipants_chatParticipantsForbidden_layer132();
            case TLRPC.TL_chatParticipantsForbidden_old.constructor:
                return new TLRPC.TL_chatParticipantsForbidden_old();
        }
        return null;
    }
}
