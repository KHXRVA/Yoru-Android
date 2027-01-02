// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

import java.util.ArrayList;

public abstract class TLGen_updates_Difference extends TLObject {
    public ArrayList<TLRPC.ForumTopic> topics;
    public ArrayList<TLRPC.Message> new_messages = new ArrayList<>();
    public ArrayList<TLGen_EncryptedMessage> new_encrypted_messages = new ArrayList<>();
    public ArrayList<TLGen_Update> other_updates = new ArrayList<>();
    public ArrayList<TLGen_Chat> chats = new ArrayList<>();
    public ArrayList<TLGen_User> users = new ArrayList<>();
    public TLGen_updates_State state;
    public TLGen_updates_State intermediate_state;
    public int pts;
    public int date;
    public int seq;

    public static TLGen_updates_Difference TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("updates.Difference", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_updates_Difference fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_updates_Difference_difference.constructor:
                return new TLGen_updates_Difference_difference();
            case TLGen_updates_Difference_differenceEmpty.constructor:
                return new TLGen_updates_Difference_differenceEmpty();
            case TLGen_updates_Difference_differenceSlice.constructor:
                return new TLGen_updates_Difference_differenceSlice();
            case TLGen_updates_Difference_differenceTooLong.constructor:
                return new TLGen_updates_Difference_differenceTooLong();
        }
        return null;
    }
}
