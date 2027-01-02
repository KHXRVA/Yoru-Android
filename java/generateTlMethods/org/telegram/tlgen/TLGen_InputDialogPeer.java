// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_InputDialogPeer extends TLObject {
    public static TLGen_InputDialogPeer TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("InputDialogPeer", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_InputDialogPeer fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_InputDialogPeer_inputDialogPeer.constructor:
                return new TLGen_InputDialogPeer_inputDialogPeer();
            case TLGen_InputDialogPeer_inputDialogPeerCommunity.constructor:
                return new TLGen_InputDialogPeer_inputDialogPeerCommunity();
            case TLGen_InputDialogPeer_inputDialogPeerFolder.constructor:
                return new TLGen_InputDialogPeer_inputDialogPeerFolder();
        }
        return null;
    }
}
