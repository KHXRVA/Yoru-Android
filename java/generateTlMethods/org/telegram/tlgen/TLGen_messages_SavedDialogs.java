// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_messages_SavedDialogs extends TLObject {
    public static TLGen_messages_SavedDialogs TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("messages.SavedDialogs", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_messages_SavedDialogs fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_messages_SavedDialogs_savedDialogs.constructor:
                return new TLGen_messages_SavedDialogs_savedDialogs();
            case TLGen_messages_SavedDialogs_savedDialogsNotModified.constructor:
                return new TLGen_messages_SavedDialogs_savedDialogsNotModified();
            case TLGen_messages_SavedDialogs_savedDialogsSlice.constructor:
                return new TLGen_messages_SavedDialogs_savedDialogsSlice();
        }
        return null;
    }
}
