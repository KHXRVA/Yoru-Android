// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

import java.util.ArrayList;

public abstract class TLGen_aicompose_Tones extends TLObject {
    public ArrayList<TLGen_User> users = new ArrayList<>();

    public static TLGen_aicompose_Tones TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("aicompose.Tones", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_aicompose_Tones fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_aicompose_Tones_tones.constructor:
                return new TLGen_aicompose_Tones_tones();
            case TLGen_aicompose_Tones_tonesNotModified.constructor:
                return new TLGen_aicompose_Tones_tonesNotModified();
        }
        return null;
    }
}
