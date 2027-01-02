// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_StarsTransactionPeer extends TLObject {
    public TLGen_Peer peer;

    public static TLGen_StarsTransactionPeer TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("StarsTransactionPeer", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_StarsTransactionPeer fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_StarsTransactionPeer_starsTransactionPeer.constructor:
                return new TLGen_StarsTransactionPeer_starsTransactionPeer();
            case TLGen_StarsTransactionPeer_starsTransactionPeerAPI.constructor:
                return new TLGen_StarsTransactionPeer_starsTransactionPeerAPI();
            case TLGen_StarsTransactionPeer_starsTransactionPeerAds.constructor:
                return new TLGen_StarsTransactionPeer_starsTransactionPeerAds();
            case TLGen_StarsTransactionPeer_starsTransactionPeerAppStore.constructor:
                return new TLGen_StarsTransactionPeer_starsTransactionPeerAppStore();
            case TLGen_StarsTransactionPeer_starsTransactionPeerFragment.constructor:
                return new TLGen_StarsTransactionPeer_starsTransactionPeerFragment();
            case TLGen_StarsTransactionPeer_starsTransactionPeerPlayMarket.constructor:
                return new TLGen_StarsTransactionPeer_starsTransactionPeerPlayMarket();
            case TLGen_StarsTransactionPeer_starsTransactionPeerPremiumBot.constructor:
                return new TLGen_StarsTransactionPeer_starsTransactionPeerPremiumBot();
            case TLGen_StarsTransactionPeer_starsTransactionPeerUnsupported.constructor:
                return new TLGen_StarsTransactionPeer_starsTransactionPeerUnsupported();
        }
        return null;
    }
}
