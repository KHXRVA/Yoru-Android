// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_messages_SavedReactionTags_savedReactionTags extends TLGen_messages_SavedReactionTags {
    public static final int constructor = 0x3259950a;

    public ArrayList<TLGen_SavedReactionTag> tags = new ArrayList<>();

    @Override
    public String getName() {
        return "messages.savedReactionTags";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        tags = Vector.deserialize(stream, TLGen_SavedReactionTag::TLdeserialize, exception);
        hash = stream.readInt64(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        Vector.serialize(stream, tags);
        stream.writeInt64(hash);
    }
}
