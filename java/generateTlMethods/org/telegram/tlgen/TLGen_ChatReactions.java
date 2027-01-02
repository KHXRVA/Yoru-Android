// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_ChatReactions extends TLObject {
    public static TLGen_ChatReactions TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("ChatReactions", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_ChatReactions fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_ChatReactions_chatReactionsAll.constructor:
                return new TLGen_ChatReactions_chatReactionsAll();
            case TLGen_ChatReactions_chatReactionsNone.constructor:
                return new TLGen_ChatReactions_chatReactionsNone();
            case TLGen_ChatReactions_chatReactionsSome.constructor:
                return new TLGen_ChatReactions_chatReactionsSome();
        }
        return null;
    }
}
