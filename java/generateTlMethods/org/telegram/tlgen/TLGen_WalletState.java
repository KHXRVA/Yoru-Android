// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_WalletState extends TLObject {
    public static TLGen_WalletState TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("WalletState", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_WalletState fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_WalletState_walletState.constructor:
                return new TLGen_WalletState_walletState();
            case TLGen_WalletState_walletStateEmpty.constructor:
                return new TLGen_WalletState_walletStateEmpty();
        }
        return null;
    }
}
