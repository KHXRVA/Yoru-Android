// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_messages_SavedReactionTags extends TLObject {
    public long hash;

    public static TLGen_messages_SavedReactionTags TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("messages.SavedReactionTags", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_messages_SavedReactionTags fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_messages_SavedReactionTags_savedReactionTags.constructor:
                return new TLGen_messages_SavedReactionTags_savedReactionTags();
            case TLGen_messages_SavedReactionTags_savedReactionTagsNotModified.constructor:
                return new TLGen_messages_SavedReactionTags_savedReactionTagsNotModified();
        }
        return null;
    }
}
