// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_InputGame extends TLObject {
    public TLGen_InputUser bot_id;
    public String short_name;

    public static TLGen_InputGame TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("InputGame", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_InputGame fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_InputGame_inputGameID.constructor:
                return new TLGen_InputGame_inputGameID();
            case TLGen_InputGame_inputGameShortName.constructor:
                return new TLGen_InputGame_inputGameShortName();
        }
        return null;
    }
}
