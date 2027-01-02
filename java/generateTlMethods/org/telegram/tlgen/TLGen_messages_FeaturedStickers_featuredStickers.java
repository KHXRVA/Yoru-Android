// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_messages_FeaturedStickers_featuredStickers extends TLGen_messages_FeaturedStickers {
    public static final int constructor = 0xbe382906;

    private int flags;
    public boolean premium;
    public long hash;
    public int count;
    public ArrayList<TLGen_StickerSetCovered> sets = new ArrayList<>();
    public ArrayList<Long> unread = new ArrayList<>();

    @Override
    public String getName() {
        return "messages.featuredStickers";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        premium = hasFlag(flags, FLAG_0);
        hash = stream.readInt64(exception);
        count = stream.readInt32(exception);
        sets = Vector.deserialize(stream, TLGen_StickerSetCovered::TLdeserialize, exception);
        unread = Vector.deserializeLong(stream, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, premium);
        stream.writeInt32(flags);
        stream.writeInt64(hash);
        stream.writeInt32(count);
        Vector.serialize(stream, sets);
        Vector.serializeLong(stream, unread);
    }
}
