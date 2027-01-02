// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_account_SavedMusicIds extends TLObject {
    public static TLGen_account_SavedMusicIds TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("account.SavedMusicIds", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_account_SavedMusicIds fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_account_SavedMusicIds_savedMusicIds.constructor:
                return new TLGen_account_SavedMusicIds_savedMusicIds();
            case TLGen_account_SavedMusicIds_savedMusicIdsNotModified.constructor:
                return new TLGen_account_SavedMusicIds_savedMusicIdsNotModified();
        }
        return null;
    }
}
