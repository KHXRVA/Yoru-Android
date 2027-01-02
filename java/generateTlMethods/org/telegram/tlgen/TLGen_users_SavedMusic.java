// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_users_SavedMusic extends TLObject {
    public static TLGen_users_SavedMusic TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("users.SavedMusic", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_users_SavedMusic fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_users_SavedMusic_savedMusic.constructor:
                return new TLGen_users_SavedMusic_savedMusic();
            case TLGen_users_SavedMusic_savedMusicNotModified.constructor:
                return new TLGen_users_SavedMusic_savedMusicNotModified();
        }
        return null;
    }
}
