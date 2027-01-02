// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_messages_EmojiGroups_emojiGroups extends TLGen_messages_EmojiGroups {
    public static final int constructor = 0x881fb94b;

    public int hash;
    public ArrayList<TLGen_EmojiGroup> groups = new ArrayList<>();

    @Override
    public String getName() {
        return "messages.emojiGroups";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        hash = stream.readInt32(exception);
        groups = Vector.deserialize(stream, TLGen_EmojiGroup::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(hash);
        Vector.serialize(stream, groups);
    }
}
