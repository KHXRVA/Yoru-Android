// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_account_SavedRingtones extends TLObject {
    public static TLGen_account_SavedRingtones TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("account.SavedRingtones", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_account_SavedRingtones fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_account_SavedRingtones_savedRingtones.constructor:
                return new TLGen_account_SavedRingtones_savedRingtones();
            case TLGen_account_SavedRingtones_savedRingtonesNotModified.constructor:
                return new TLGen_account_SavedRingtones_savedRingtonesNotModified();
        }
        return null;
    }
}
