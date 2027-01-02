// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_messages_searchStickers extends TLMethod<TLGen_messages_FoundStickers> {
    public static final int constructor = 0x29b1c66a;

    private int flags;
    public boolean emojis;
    public String q;
    public String emoticon;
    public ArrayList<String> lang_code = new ArrayList<>();
    public int offset;
    public int limit;
    public long hash;

    @Override
    public String getName() {
        return "messages.searchStickers";
    }

    @Override
    public TLGen_messages_FoundStickers deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_FoundStickers.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, emojis);
        stream.writeInt32(flags);
        stream.writeString(q);
        stream.writeString(emoticon);
        Vector.serializeString(stream, lang_code);
        stream.writeInt32(offset);
        stream.writeInt32(limit);
        stream.writeInt64(hash);
    }
}
