// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_messages_SavedReactionTags_savedReactionTagsNotModified extends TLGen_messages_SavedReactionTags {
    public static final int constructor = 0x889b59ef;

    @Override
    public String getName() {
        return "messages.savedReactionTagsNotModified";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
