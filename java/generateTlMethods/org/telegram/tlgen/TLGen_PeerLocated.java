// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_PeerLocated extends TLObject {
    public static TLGen_PeerLocated TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("PeerLocated", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_PeerLocated fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_PeerLocated_peerLocated.constructor:
                return new TLGen_PeerLocated_peerLocated();
            case TLGen_PeerLocated_peerSelfLocated.constructor:
                return new TLGen_PeerLocated_peerSelfLocated();
        }
        return null;
    }
}
