// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_InputPasskeyResponse extends TLObject {
    public static TLGen_InputPasskeyResponse TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("InputPasskeyResponse", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_InputPasskeyResponse fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_InputPasskeyResponse_inputPasskeyResponseLogin.constructor:
                return new TLGen_InputPasskeyResponse_inputPasskeyResponseLogin();
            case TLGen_InputPasskeyResponse_inputPasskeyResponseRegister.constructor:
                return new TLGen_InputPasskeyResponse_inputPasskeyResponseRegister();
        }
        return null;
    }
}
