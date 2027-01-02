// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_NotifyPeer extends TLObject {
    public static TLGen_NotifyPeer TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("NotifyPeer", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_NotifyPeer fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_NotifyPeer_notifyBroadcasts.constructor:
                return new TLGen_NotifyPeer_notifyBroadcasts();
            case TLGen_NotifyPeer_notifyChats.constructor:
                return new TLGen_NotifyPeer_notifyChats();
            case TLGen_NotifyPeer_notifyCommunity.constructor:
                return new TLGen_NotifyPeer_notifyCommunity();
            case TLGen_NotifyPeer_notifyForumTopic.constructor:
                return new TLGen_NotifyPeer_notifyForumTopic();
            case TLGen_NotifyPeer_notifyPeer.constructor:
                return new TLGen_NotifyPeer_notifyPeer();
            case TLGen_NotifyPeer_notifyUsers.constructor:
                return new TLGen_NotifyPeer_notifyUsers();
        }
        return null;
    }
}
