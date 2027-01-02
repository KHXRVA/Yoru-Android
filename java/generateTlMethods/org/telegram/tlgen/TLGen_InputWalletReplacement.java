// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_InputWalletReplacement extends TLObject {
    public static TLGen_InputWalletReplacement TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("InputWalletReplacement", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_InputWalletReplacement fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_InputWalletReplacement_inputWalletImported.constructor:
                return new TLGen_InputWalletReplacement_inputWalletImported();
            case TLGen_InputWalletReplacement_inputWalletNew.constructor:
                return new TLGen_InputWalletReplacement_inputWalletNew();
        }
        return null;
    }
}
