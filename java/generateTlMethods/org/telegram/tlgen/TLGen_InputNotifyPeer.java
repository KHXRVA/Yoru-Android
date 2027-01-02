// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_InputNotifyPeer extends TLObject {
    public static TLGen_InputNotifyPeer TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("InputNotifyPeer", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_InputNotifyPeer fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_InputNotifyPeer_inputNotifyBroadcasts.constructor:
                return new TLGen_InputNotifyPeer_inputNotifyBroadcasts();
            case TLGen_InputNotifyPeer_inputNotifyChats.constructor:
                return new TLGen_InputNotifyPeer_inputNotifyChats();
            case TLGen_InputNotifyPeer_inputNotifyCommunity.constructor:
                return new TLGen_InputNotifyPeer_inputNotifyCommunity();
            case TLGen_InputNotifyPeer_inputNotifyForumTopic.constructor:
                return new TLGen_InputNotifyPeer_inputNotifyForumTopic();
            case TLGen_InputNotifyPeer_inputNotifyPeer.constructor:
                return new TLGen_InputNotifyPeer_inputNotifyPeer();
            case TLGen_InputNotifyPeer_inputNotifyUsers.constructor:
                return new TLGen_InputNotifyPeer_inputNotifyUsers();
        }
        return null;
    }
}
