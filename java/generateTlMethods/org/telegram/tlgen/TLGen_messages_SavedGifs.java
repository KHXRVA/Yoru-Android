// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_messages_SavedGifs extends TLObject {
    public static TLGen_messages_SavedGifs TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("messages.SavedGifs", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_messages_SavedGifs fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_messages_SavedGifs_savedGifs.constructor:
                return new TLGen_messages_SavedGifs_savedGifs();
            case TLGen_messages_SavedGifs_savedGifsNotModified.constructor:
                return new TLGen_messages_SavedGifs_savedGifsNotModified();
        }
        return null;
    }
}
