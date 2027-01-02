// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_messages_AvailableReactions extends TLObject {
    public static TLGen_messages_AvailableReactions TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("messages.AvailableReactions", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_messages_AvailableReactions fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_messages_AvailableReactions_availableReactions.constructor:
                return new TLGen_messages_AvailableReactions_availableReactions();
            case TLGen_messages_AvailableReactions_availableReactionsNotModified.constructor:
                return new TLGen_messages_AvailableReactions_availableReactionsNotModified();
        }
        return null;
    }
}
