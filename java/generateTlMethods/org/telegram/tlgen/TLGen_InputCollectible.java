// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_InputCollectible extends TLObject {
    public static TLGen_InputCollectible TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("InputCollectible", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_InputCollectible fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_InputCollectible_inputCollectiblePhone.constructor:
                return new TLGen_InputCollectible_inputCollectiblePhone();
            case TLGen_InputCollectible_inputCollectibleUsername.constructor:
                return new TLGen_InputCollectible_inputCollectibleUsername();
        }
        return null;
    }
}
