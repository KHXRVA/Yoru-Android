// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_DialogPeer extends TLObject {
    public static TLGen_DialogPeer TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("DialogPeer", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_DialogPeer fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_DialogPeer_dialogPeer.constructor:
                return new TLGen_DialogPeer_dialogPeer();
            case TLGen_DialogPeer_dialogPeerCommunity.constructor:
                return new TLGen_DialogPeer_dialogPeerCommunity();
            case TLGen_DialogPeer_dialogPeerFolder.constructor:
                return new TLGen_DialogPeer_dialogPeerFolder();
        }
        return null;
    }
}
