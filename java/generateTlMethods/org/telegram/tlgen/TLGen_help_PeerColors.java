// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_help_PeerColors extends TLObject {
    public static TLGen_help_PeerColors TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("help.PeerColors", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_help_PeerColors fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_help_PeerColors_peerColors.constructor:
                return new TLGen_help_PeerColors_peerColors();
            case TLGen_help_PeerColors_peerColorsNotModified.constructor:
                return new TLGen_help_PeerColors_peerColorsNotModified();
        }
        return null;
    }
}
