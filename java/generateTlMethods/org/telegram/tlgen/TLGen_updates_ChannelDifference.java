// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

import java.util.ArrayList;

public abstract class TLGen_updates_ChannelDifference extends TLObject {
    public int flags;
    public boolean isFinal;
    public int pts;
    public int timeout;
    public ArrayList<TLRPC.Message> new_messages = new ArrayList<>();
    public ArrayList<TLGen_Update> other_updates = new ArrayList<>();
    public ArrayList<TLGen_Chat> chats = new ArrayList<>();
    public ArrayList<TLGen_User> users = new ArrayList<>();
    public ArrayList<TLRPC.Message> messages = new ArrayList<>();

    public static TLGen_updates_ChannelDifference TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("updates.ChannelDifference", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_updates_ChannelDifference fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_updates_ChannelDifference_channelDifference.constructor:
                return new TLGen_updates_ChannelDifference_channelDifference();
            case TLGen_updates_ChannelDifference_channelDifferenceEmpty.constructor:
                return new TLGen_updates_ChannelDifference_channelDifferenceEmpty();
            case TLGen_updates_ChannelDifference_channelDifferenceTooLong.constructor:
                return new TLGen_updates_ChannelDifference_channelDifferenceTooLong();
        }
        return null;
    }
}
