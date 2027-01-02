// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_Peer extends TLObject {
    public long user_id;
    public long chat_id;
    public long channel_id;

    public static TLGen_Peer TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("Peer", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_Peer fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_Peer_peerChannel.constructor:
                return new TLGen_Peer_peerChannel();
            case TLGen_Peer_peerChannel_layer132.constructor:
                return new TLGen_Peer_peerChannel_layer132();
            case TLGen_Peer_peerChat.constructor:
                return new TLGen_Peer_peerChat();
            case TLGen_Peer_peerChat_layer132.constructor:
                return new TLGen_Peer_peerChat_layer132();
            case TLGen_Peer_peerUser.constructor:
                return new TLGen_Peer_peerUser();
            case TLGen_Peer_peerUser_layer132.constructor:
                return new TLGen_Peer_peerUser_layer132();
        }
        return null;
    }
}
