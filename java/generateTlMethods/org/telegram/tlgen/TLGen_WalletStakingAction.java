// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;
import org.telegram.tgnet.TLParseException;

public enum TLGen_WalletStakingAction implements TLEnum {
    walletStakingActionDeposit(0x55b9ed3b),
    walletStakingActionWithdraw(0xf18bd73),
    walletStakingActionWithdrawPending(0x34e46ca8);

    private final int constructor;

    TLGen_WalletStakingAction(int constructor) {
        this.constructor = constructor;
    }

    public static TLGen_WalletStakingAction TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_WalletStakingAction result = fromConstructor(constructor);
        if (result == null) {
            TLParseException.doThrowOrLog(stream, "WalletStakingAction", constructor, exception);
        }
        return result;
    }

    private static TLGen_WalletStakingAction fromConstructor(int constructor) {
        switch (constructor) {
            case 0x55b9ed3b:
                return walletStakingActionDeposit;
            case 0xf18bd73:
                return walletStakingActionWithdraw;
            case 0x34e46ca8:
                return walletStakingActionWithdrawPending;
        }
        return null;
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
