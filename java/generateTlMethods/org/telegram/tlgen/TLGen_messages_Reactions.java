// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_messages_Reactions extends TLObject {
    public static TLGen_messages_Reactions TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("messages.Reactions", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_messages_Reactions fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_messages_Reactions_reactions.constructor:
                return new TLGen_messages_Reactions_reactions();
            case TLGen_messages_Reactions_reactionsNotModified.constructor:
                return new TLGen_messages_Reactions_reactionsNotModified();
        }
        return null;
    }
}
