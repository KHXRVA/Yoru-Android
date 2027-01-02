// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_help_PeerColorSet extends TLObject {
    public static TLGen_help_PeerColorSet TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("help.PeerColorSet", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_help_PeerColorSet fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_help_PeerColorSet_peerColorProfileSet.constructor:
                return new TLGen_help_PeerColorSet_peerColorProfileSet();
            case TLGen_help_PeerColorSet_peerColorSet.constructor:
                return new TLGen_help_PeerColorSet_peerColorSet();
        }
        return null;
    }
}
