// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_InputPeer extends TLObject {
    public TLGen_InputPeer peer;
    public int msg_id;
    public long user_id;
    public long channel_id;
    public long chat_id;
    public long access_hash;

    public static TLGen_InputPeer TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("InputPeer", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_InputPeer fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_InputPeer_inputPeerChannel.constructor:
                return new TLGen_InputPeer_inputPeerChannel();
            case TLGen_InputPeer_inputPeerChannel_layer132.constructor:
                return new TLGen_InputPeer_inputPeerChannel_layer132();
            case TLGen_InputPeer_inputPeerChannelFromMessage.constructor:
                return new TLGen_InputPeer_inputPeerChannelFromMessage();
            case TLGen_InputPeer_inputPeerChannelFromMessage_layer132.constructor:
                return new TLGen_InputPeer_inputPeerChannelFromMessage_layer132();
            case TLGen_InputPeer_inputPeerChat.constructor:
                return new TLGen_InputPeer_inputPeerChat();
            case TLGen_InputPeer_inputPeerChat_layer132.constructor:
                return new TLGen_InputPeer_inputPeerChat_layer132();
            case TLGen_InputPeer_inputPeerEmpty.constructor:
                return new TLGen_InputPeer_inputPeerEmpty();
            case TLGen_InputPeer_inputPeerSelf.constructor:
                return new TLGen_InputPeer_inputPeerSelf();
            case TLGen_InputPeer_inputPeerUser.constructor:
                return new TLGen_InputPeer_inputPeerUser();
            case TLGen_InputPeer_inputPeerUser_layer132.constructor:
                return new TLGen_InputPeer_inputPeerUser_layer132();
            case TLGen_InputPeer_inputPeerUserFromMessage.constructor:
                return new TLGen_InputPeer_inputPeerUserFromMessage();
            case TLGen_InputPeer_inputPeerUserFromMessage_layer132.constructor:
                return new TLGen_InputPeer_inputPeerUserFromMessage_layer132();
        }
        return null;
    }
}
